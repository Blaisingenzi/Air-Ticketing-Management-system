package view;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class MomoService {

    // ── Step 1: Create API User ──────────────────────────────────────────────
    public static void createApiUser(String referenceId) throws Exception {
        URL url = new URL(MomoConfig.BASE_URL + "/v1_0/apiuser");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("X-Reference-Id", referenceId);
        conn.setRequestProperty("Ocp-Apim-Subscription-Key", MomoConfig.SUBSCRIPTION_KEY);
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);

        String body = "{\"providerCallbackHost\": \"webhook.site\"}";
        try (OutputStream os = conn.getOutputStream()) {
            os.write(body.getBytes(StandardCharsets.UTF_8));
        }

        int code = conn.getResponseCode();
        if (code != 201) {
            throw new Exception("createApiUser failed: HTTP " + code + " - " + readResponse(conn));
        }
    }

    // ── Step 2: Create API Key ───────────────────────────────────────────────
    public static String createApiKey(String referenceId) throws Exception {
        URL url = new URL(MomoConfig.BASE_URL + "/v1_0/apiuser/" + referenceId + "/apikey");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Ocp-Apim-Subscription-Key", MomoConfig.SUBSCRIPTION_KEY);
        conn.setRequestProperty("Content-Length", "0");
        conn.setDoOutput(true);
        conn.getOutputStream().close();

        int code = conn.getResponseCode();
        if (code != 201) {
            throw new Exception("createApiKey failed: HTTP " + code + " - " + readResponse(conn));
        }

        String response = readResponse(conn);
        return response.replaceAll(".*\"apiKey\"\\s*:\\s*\"([^\"]+)\".*", "$1");
    }

    // ── Step 3: Get Access Token ─────────────────────────────────────────────
    public static String getAccessToken(String apiUserId, String apiKey) throws Exception {
        URL url = new URL(MomoConfig.BASE_URL + "/collection/token/");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");

        String credentials = Base64.getEncoder().encodeToString((apiUserId + ":" + apiKey).getBytes(StandardCharsets.UTF_8));
        conn.setRequestProperty("Authorization", "Basic " + credentials);
        conn.setRequestProperty("Ocp-Apim-Subscription-Key", MomoConfig.SUBSCRIPTION_KEY);
        conn.setRequestProperty("Content-Length", "0");
        conn.setDoOutput(true);
        conn.getOutputStream().close();

        int code = conn.getResponseCode();
        if (code != 200) {
            throw new Exception("getAccessToken failed: HTTP " + code + " - " + readResponse(conn));
        }

        String response = readResponse(conn);
        return response.replaceAll(".*\"access_token\"\\s*:\\s*\"([^\"]+)\".*", "$1");
    }

    // ── Step 4: Request To Pay ───────────────────────────────────────────────
    public static String requestToPay(String accessToken, String referenceId,
                                       String phoneNumber, double amount) throws Exception {
        URL url = new URL(MomoConfig.BASE_URL + "/collection/v1_0/requesttopay");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Authorization", "Bearer " + accessToken);
        conn.setRequestProperty("X-Reference-Id", referenceId);
        conn.setRequestProperty("X-Target-Environment", MomoConfig.ENVIRONMENT);
        conn.setRequestProperty("Ocp-Apim-Subscription-Key", MomoConfig.SUBSCRIPTION_KEY);
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);

        String amountStr = String.format("%.0f", amount);
        String body = "{"
                + "\"amount\": \"" + amountStr + "\","
                + "\"currency\": \"" + MomoConfig.CURRENCY + "\","
                + "\"externalId\": \"" + referenceId + "\","
                + "\"payer\": {"
                + "  \"partyIdType\": \"MSISDN\","
                + "  \"partyId\": \"" + phoneNumber + "\""
                + "},"
                + "\"payerMessage\": \"Flight Booking Payment\","
                + "\"payeeNote\": \"Air Ticketing System\""
                + "}";

        try (OutputStream os = conn.getOutputStream()) {
            os.write(body.getBytes(StandardCharsets.UTF_8));
        }

        int code = conn.getResponseCode();
        if (code != 202) {
            throw new Exception("requestToPay failed: HTTP " + code + " - " + readResponse(conn));
        }
        return referenceId;
    }

    // ── Step 5: Check Payment Status ────────────────────────────────────────
    public static String getPaymentStatus(String accessToken, String referenceId) throws Exception {
        URL url = new URL(MomoConfig.BASE_URL + "/collection/v1_0/requesttopay/" + referenceId);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("Authorization", "Bearer " + accessToken);
        conn.setRequestProperty("X-Target-Environment", MomoConfig.ENVIRONMENT);
        conn.setRequestProperty("Ocp-Apim-Subscription-Key", MomoConfig.SUBSCRIPTION_KEY);

        int code = conn.getResponseCode();
        if (code != 200) {
            throw new Exception("getPaymentStatus failed: HTTP " + code);
        }

        String response = readResponse(conn);
        // extract "status" field: PENDING, SUCCESSFUL, FAILED
        return response.replaceAll(".*\"status\"\\s*:\\s*\"([^\"]+)\".*", "$1");
    }

    // ── Helper ───────────────────────────────────────────────────────────────
    private static String readResponse(HttpURLConnection conn) throws Exception {
        InputStream is;
        try { is = conn.getInputStream(); }
        catch (IOException e) { is = conn.getErrorStream(); }
        if (is == null) return "";
        try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) sb.append(line);
            return sb.toString();
        }
    }
}
