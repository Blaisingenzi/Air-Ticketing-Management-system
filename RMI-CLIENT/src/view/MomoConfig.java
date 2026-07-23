package view;

import java.util.UUID;

public class MomoConfig {

    public static final String BASE_URL         = "https://sandbox.momodeveloper.mtn.com";
    public static final String SUBSCRIPTION_KEY = "16d759a0b180466a92c02b36ce823c06";
    public static final String ENVIRONMENT      = "sandbox";
    public static final String CURRENCY         = "EUR"; // Sandbox only supports EUR
    public static final String CALLBACK_URL     = "https://webhook.site/your-unique-id";

    public static String newUUID() {
        return UUID.randomUUID().toString();
    }
}
