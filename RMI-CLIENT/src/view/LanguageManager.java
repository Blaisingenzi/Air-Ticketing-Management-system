package view;

import java.util.HashMap;
import java.util.Map;

public class LanguageManager {

    public enum Language {
        ENGLISH("English"),
        FRENCH("Français"),
        KINYARWANDA("Kinyarwanda");

        private final String displayName;
        Language(String displayName) { this.displayName = displayName; }
        public String getDisplayName() { return displayName; }
        public String toString() { return displayName; }
    }

    private static Language current = Language.ENGLISH;
    private static final Map<String, Map<Language, String>> translations = new HashMap<>();

    static {
        // ── Login ──────────────────────────────────────────────────────────
        add("login.title",          "Sign In to Your Account",       "Connectez-vous à votre compte",     "Injira muri konti yawe");
        add("login.username",       "Username *",                    "Nom d'utilisateur *",               "Izina ryo kwinjira *");
        add("login.password",       "Password *",                    "Mot de passe *",                    "Ijambo banga *");
        add("login.button",         "LOGIN",                         "CONNEXION",                         "INJIRA");
        add("login.footer",         "Enter your credentials and complete OTP verification",
                                    "Entrez vos identifiants et complétez la vérification OTP",
                                    "Injiza amakuru yawe hanyuma uzuza kugenzura OTP");

        // ── OTP ────────────────────────────────────────────────────────────
        add("otp.title",            "TWO-FACTOR AUTHENTICATION",     "AUTHENTIFICATION À DEUX FACTEURS", "KWEMEZA INSHURO EBYIRI");
        add("otp.subtitle",         "Enter the OTP sent to your registered email address",
                                    "Entrez l'OTP envoyé à votre adresse e-mail enregistrée",
                                    "Injiza OTP yoherejwe kuri imeyili yawe");
        add("otp.formtitle",        "Enter Your One-Time Password",  "Entrez votre mot de passe unique", "Injiza ijambo banga rimwe");
        add("otp.label",            "OTP Code *",                    "Code OTP *",                       "Kode OTP *");
        add("otp.verify",           "VERIFY OTP",                    "VÉRIFIER OTP",                     "EMEZA OTP");
        add("otp.back",             "BACK",                          "RETOUR",                           "SUBIRA INYUMA");
        add("otp.footer",           "OTP expires in 5 minutes. Do not share it with anyone.",
                                    "L'OTP expire dans 5 minutes. Ne le partagez avec personne.",
                                    "OTP irangira mu minota 5. Ntuyisangire n'umuntu.");
        add("otp.sending",          "Sending authentication code to your email...",
                                    "Envoi du code d'authentification à votre e-mail...",
                                    "Kohereza kode yo kwemeza kuri imeyili yawe...");
        add("otp.verifying",        "Verifying authentication code...",
                                    "Vérification du code d'authentification...",
                                    "Kugenzura kode yo kwemeza...");

        // ── Dashboard ──────────────────────────────────────────────────────
        add("dash.title",           "AIRLINE TICKETING SYSTEM",      "SYSTÈME DE BILLETTERIE AÉRIENNE",  "SISITEMU Y'INGUZANYO Z'INDEGE");
        add("dash.subtitle",        "Distributed Management Platform  |  INGENZI DEVS",
                                    "Plateforme de gestion distribuée  |  INGENZI DEVS",
                                    "Urubuga rw'ubuyobozi  |  INGENZI DEVS");
        add("dash.flight",          "  Flight Management",           "  Gestion des vols",               "  Gucunga indege");
        add("dash.passenger",       "  Passenger Management",        "  Gestion des passagers",          "  Gucunga abagenzi");
        add("dash.booking",         "  Booking Management",          "  Gestion des réservations",       "  Gukora rezarvasiyo");
        add("dash.ticket",          "  Ticket Management",           "  Gestion des billets",            "  Gucunga amatike");
        add("dash.route",           "  Route Management",            "  Gestion des routes",             "  Gucunga inzira");
        add("dash.report",          "  Reports and Export",          "  Rapports et exportation",        "  Raporo no kohereza");
        add("dash.usermgt",         "  User Management  [ADMIN ONLY]","  Gestion des utilisateurs  [ADMIN SEULEMENT]", "  Gucunga abakoresha  [ADMIN GUSA]");
        add("dash.logout",          "  Logout",                      "  Déconnexion",                    "  Sohoka");

        // ── Flight Module ──────────────────────────────────────────────────
        add("flight.title",         "FLIGHT MANAGEMENT",             "GESTION DES VOLS",                 "GUCUNGA INDEGE");
        add("flight.subtitle",      "Create, update, delete and search flight records",
                                    "Créer, mettre à jour, supprimer et rechercher des vols",
                                    "Kurema, guhindura, gusiba no gushakisha indege");
        add("flight.number",        "Flight Number *",               "Numéro de vol *",                  "Inomero y'indege *");
        add("flight.aircraft",      "Aircraft Type",                 "Type d'aéronef",                   "Ubwoko bw'indege");
        add("flight.route",         "Route *",                       "Route *",                          "Inzira *");
        add("flight.departure",     "Departure *",                   "Départ *",                         "Gutangira *");
        add("flight.arrival",       "Arrival *",                     "Arrivée *",                        "Kugeraho *");
        add("flight.seats",         "Total Seats *",                 "Sièges totaux *",                  "Intebe zose *");
        add("flight.fare",          "Base Fare (USD) *",             "Tarif de base (USD) *",            "Igiciro cy'ibanze (USD) *");
        add("flight.status",        "Status *",                      "Statut *",                         "Imimerere *");
        add("flight.search",        "Search by Flight No / Route:",  "Rechercher par N° de vol / Route:", "Shakisha inomero y'indege / inzira:");

        // ── Passenger Module ───────────────────────────────────────────────
        add("pax.title",            "PASSENGER MANAGEMENT",          "GESTION DES PASSAGERS",            "GUCUNGA ABAGENZI");
        add("pax.subtitle",         "Register, update, delete and search passenger records",
                                    "Enregistrer, mettre à jour, supprimer et rechercher des passagers",
                                    "Kwandika, guhindura, gusiba no gushakisha abagenzi");
        add("pax.name",             "Full Name *",                   "Nom complet *",                    "Amazina yose *");
        add("pax.dob",              "Date of Birth *",               "Date de naissance *",              "Itariki y'amavuko *");
        add("pax.nationality",      "Nationality",                   "Nationalité",                      "Ubwenegihugu");
        add("pax.passport",         "Passport Number *",             "Numéro de passeport *",            "Inomero ya pasiporo *");
        add("pax.email",            "Email Address *",               "Adresse e-mail *",                 "Imeyili *");
        add("pax.phone",            "Phone Number",                  "Numéro de téléphone",              "Inomero ya telefoni");
        add("pax.username",         "Username *",                    "Nom d'utilisateur *",              "Izina ryo kwinjira *");
        add("pax.password",         "Password *",                    "Mot de passe *",                   "Ijambo banga *");
        add("pax.role",             "Role *",                        "Rôle *",                           "Uruhare *");
        add("pax.search",           "Search by Name / Passport / Email:", "Rechercher par Nom / Passeport / E-mail:", "Shakisha izina / pasiporo / imeyili:");

        // ── Booking Module ─────────────────────────────────────────────────
        add("book.title",           "BOOKING MANAGEMENT",            "GESTION DES RÉSERVATIONS",         "GUKORA REZARVASIYO");
        add("book.subtitle",        "Create, confirm, cancel and manage flight bookings",
                                    "Créer, confirmer, annuler et gérer les réservations de vols",
                                    "Kurema, kwemeza, guhagarika no gukora rezarvasiyo");
        add("book.flight",          "Flight *",                      "Vol *",                            "Indege *");
        add("book.passengers",      "Passengers * (search and select)", "Passagers * (rechercher et sélectionner)", "Abagenzi * (shakisha uhitemo)");
        add("book.seats",           "Seats Reserved *",              "Sièges réservés *",                "Intebe zifunzwe *");
        add("book.class",           "Ticket Class *",                "Classe de billet *",               "Icyiciro cy'inguzanyo *");
        add("book.status",          "Status *",                      "Statut *",                         "Imimerere *");
        add("book.search",          "Search by Reference / Flight:", "Rechercher par Référence / Vol:",  "Shakisha umubare / indege:");
        add("book.cancel",          "CANCEL BOOKING",                "ANNULER LA RÉSERVATION",           "HAGARIKA REZARVASIYO");

        // ── Ticket Module ──────────────────────────────────────────────────
        add("ticket.title",         "TICKET MANAGEMENT",             "GESTION DES BILLETS",              "GUCUNGA AMATIKE");
        add("ticket.subtitle",      "View, check-in and void passenger tickets",
                                    "Voir, enregistrer et annuler les billets des passagers",
                                    "Reba, kwinjira no guhagarika amatike y'abagenzi");
        add("ticket.search",        "Search by Ticket No / Passenger:", "Rechercher par N° de billet / Passager:", "Shakisha inomero y'itike / umugenzi:");
        add("ticket.checkin",       "CHECK-IN",                      "ENREGISTREMENT",                   "KWINJIRA");
        add("ticket.void",          "VOID TICKET",                   "ANNULER LE BILLET",                "HAGARIKA ITIKE");
        add("ticket.print",         "PRINT TICKET",                  "IMPRIMER LE BILLET",               "SOHORA ITIKE");

        // ── Route Module ───────────────────────────────────────────────────
        add("route.title",          "ROUTE MANAGEMENT",              "GESTION DES ROUTES",               "GUCUNGA INZIRA");
        add("route.subtitle",       "Define and manage airline routes (Admin only)",
                                    "Définir et gérer les routes aériennes (Admin uniquement)",
                                    "Shyiraho no gucunga inzira z'indege (Admin gusa)");
        add("route.origin",         "Origin Airport Code *",         "Code aéroport d'origine *",        "Kode ya aeroporti y'inkomoko *");
        add("route.dest",           "Destination Airport Code *",    "Code aéroport de destination *",   "Kode ya aeroporti y'intego *");
        add("route.distance",       "Distance (km) *",               "Distance (km) *",                  "Intera (km) *");
        add("route.duration",       "Duration (minutes) *",          "Durée (minutes) *",                "Igihe (iminota) *");
        add("route.multiplier",     "Fare Multiplier *",             "Multiplicateur de tarif *",        "Inshuro y'igiciro *");
        add("route.search",         "Search by Origin / Destination:", "Rechercher par Origine / Destination:", "Shakisha inkomoko / intego:");

        // ── Common buttons ─────────────────────────────────────────────────
        add("btn.save",             "SAVE",                          "ENREGISTRER",                      "BIKA");
        add("btn.update",           "UPDATE",                        "METTRE À JOUR",                    "HINDURA");
        add("btn.delete",           "DELETE",                        "SUPPRIMER",                        "SIBA");
        add("btn.clear",            "CLEAR",                         "EFFACER",                          "SIBA BYOSE");
        add("btn.search",           "SEARCH",                        "RECHERCHER",                       "SHAKISHA");
        add("btn.back",             "BACK",                          "RETOUR",                           "SUBIRA");
        add("btn.refresh",          "REFRESH",                       "ACTUALISER",                       "VUGURURA");
    }

    private static void add(String key, String en, String fr, String rw) {
        Map<Language, String> map = new HashMap<>();
        map.put(Language.ENGLISH, en);
        map.put(Language.FRENCH, fr);
        map.put(Language.KINYARWANDA, rw);
        translations.put(key, map);
    }

    public static void setLanguage(Language lang) { current = lang; }
    public static Language getLanguage() { return current; }

    public static String get(String key) {
        Map<Language, String> map = translations.get(key);
        if (map == null) return key;
        String val = map.get(current);
        return val != null ? val : key;
    }
}
