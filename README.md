# ✈️ AIrTicketing Management System

A desktop **airline ticketing platform** built on a classic **Java RMI client/server architecture**, backed by **PostgreSQL** and **Hibernate**. It handles the full lifecycle of an airline's day-to-day operations — routes, flights, passengers, bookings, and tickets — behind a role-based Swing UI with OTP two-factor login, mobile-money payments, and multilingual support.

> **Note on the name:** "AIr" is short for **Air**line, not Artificial Intelligence — this is a distributed systems / database project, not an ML project.

---

## Contents

- [Overview](#overview)
- [Architecture](#architecture)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Data Model](#data-model)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [Default Accounts](#default-accounts)
- [Configuration](#configuration)
- [Security Notes](#security-notes)
- [Roadmap Ideas](#roadmap-ideas)
- [License](#license)

---

## Overview

AIrTicketing Management System simulates an airline's back office and booking desk. A central **RMI server** owns all business logic and persistence; one or more **Swing desktop clients** connect to it over the network (or `localhost`) to log in, manage flight operations, and process bookings — much like a legacy airline reservation terminal, modernized with JPA/Hibernate, email OTP, and mobile money.

It was built as a distributed-systems learning project, so the codebase intentionally showcases:

- Multi-tier separation (client / server / shared contracts) over **Java RMI**
- **Hibernate/JPA** ORM against PostgreSQL
- Asynchronous messaging with **ActiveMQ** (with automatic fallback)
- Real-world integration patterns: email delivery, mobile money payments, PDF/Excel export

## Architecture

```
┌─────────────────────────┐        Java RMI (port 5050)        ┌──────────────────────────┐
│   Swing Desktop Client   │  ───────────────────────────────▶ │      RMI Server           │
│  (LoginForm entry point) │ ◀───────────────────────────────  │ (Server.java entry point) │
│                          │                                     │                          │
│  view/  – Swing screens  │                                     │  controller/ – bootstrap │
│  service/ – RMI stubs    │                                     │  service/    – RMI impls │
│  model/ – DTO mirrors    │                                     │  dao/        – Hibernate │
└─────────────────────────┘                                     │  notification/ – email/MQ│
                                                                  └───────────┬──────────────┘
                                                                              │ Hibernate/JDBC
                                                                              ▼
                                                                     ┌─────────────────┐
                                                                     │   PostgreSQL     │
                                                                     └─────────────────┘

Optional:  Server ──▶ ActiveMQ (OTP queue) ──▶ Consumer ──▶ Gmail SMTP ──▶ Passenger inbox
```

The server exposes five remote services — `RouteService`, `FlightService`, `PassengerService`, `BookingService`, `TicketService` — bound to an RMI registry on `127.0.0.1:5050`. The client looks these up and calls them as if they were local objects.

## Features

**Authentication & Access Control**
- Secure login with **BCrypt**-hashed passwords
- **Email OTP two-factor authentication**, sent either directly via SMTP or asynchronously through an ActiveMQ queue (falls back gracefully if the broker isn't running)
- Three roles with distinct dashboards and permissions: **Admin**, **Agent**, **Passenger**

**Core Operations**
- Route management (origin/destination airport pairs)
- Flight scheduling with live status tracking (`SCHEDULED`, `BOARDING`, `DEPARTED`, `ARRIVED`, `DELAYED`, `CANCELLED`)
- Passenger records and profile management
- Booking workflow with status tracking (`PENDING`, `CONFIRMED`, `CHECKED_IN`, `CANCELLED`)
- Ticket issuing, check-in, and voiding, with printable **PDF boarding tickets**

**Payments**
- **MTN Mobile Money (MoMo) Sandbox** integration for real request-to-pay flows
- Mock Cash / Card payment tabs for demo purposes

**Reporting**
- Flight occupancy, booking transactions, passenger manifest, and revenue summary reports
- One-click export to **PDF** (iText), **Excel** (Apache POI), and **CSV**

**Usability**
- Full UI translation across **English, French, and Kinyarwanda**
- Custom navy/gold "airline" theme, date/time pickers, and Nimbus look-and-feel

## Tech Stack

| Layer            | Technology                                                        |
|-------------------|--------------------------------------------------------------------|
| Language          | Java 8                                                             |
| Build              | Apache Ant (NetBeans project format)                               |
| Client UI         | Java Swing (NetBeans GUI Builder, `GroupLayout`)                    |
| Communication     | Java RMI                                                            |
| ORM               | Hibernate 4.3.1 (JPA annotations)                                   |
| Database          | PostgreSQL                                                          |
| Messaging         | Apache ActiveMQ 5.16 (JMS)                                          |
| Email             | JavaMail (Gmail SMTP)                                               |
| Payments          | MTN Mobile Money Collections API (sandbox)                          |
| Password hashing  | jBCrypt                                                             |
| PDF export        | iText 5.5                                                           |
| Excel export      | Apache POI 5.2                                                      |

## Data Model

```
Route  1───* Flight  1───* Booking *───* Passenger
                              │             │
                              └───1───* Ticket
```

- A `Route` connects an origin and destination airport and has many `Flight`s.
- A `Flight` has many `Booking`s.
- A `Booking` can cover multiple `Passenger`s and produces one `Ticket` per passenger.
- `Passenger` doubles as the system's **user/account** entity — it holds credentials, role, and OTP state, so admins and agents are simply passengers with an elevated `ERole`.

## Project Structure

```
AIrTicketingMgtSystem/
└── AirTicketingMgtSystemRMIClient27488/     # Swing desktop client
    ├── src/
    │   ├── model/     # Entity/enum mirrors shared with the server
    │   ├── service/   # RMI remote-interface stubs
    │   └── view/      # All Swing screens (entry point: LoginForm)
    └── build.xml
└── AirTicketingMgtSystemRMIServer27488/     # RMI server
    ├── src/
    │   ├── controller/  # Server.java (entry point), AdminSeeder, DebugSeeder
    │   ├── dao/         # Hibernate DAOs
    │   ├── model/       # JPA entities & enums
    │   ├── notification/# Email + ActiveMQ OTP delivery
    │   └── service/     # RMI interfaces + implementations
    ├── hibernate.cfg.xml
    ├── air_ticketing_management_system_db.sql
    └── build.xml
```

## Getting Started

### Prerequisites

- JDK 8
- [Apache NetBeans](https://netbeans.apache.org/) (recommended — projects are in NetBeans/Ant format) or `ant` on the command line
- PostgreSQL (running locally, default port `5432`)
- *(Optional)* Apache ActiveMQ, for asynchronous OTP delivery — the app works fine without it and falls back to sending email directly
- A Gmail account with an [app password](https://support.google.com/accounts/answer/185833) for OTP emails

### 1. Set up the database

```sql
CREATE DATABASE air_ticketing_management_system_db;
```

Start the server once (see below) — Hibernate will auto-create all tables via `hbm2ddl.auto=update`. Then seed sample data:

```bash
psql -U postgres -d air_ticketing_management_system_db -f AirTicketingMgtSystemRMIServer27488/air_ticketing_management_system_db.sql
```

This creates a handful of sample routes and two starter accounts (see [Default Accounts](#default-accounts)).

### 2. Configure credentials

Before running, update the placeholders in:

- `AirTicketingMgtSystemRMIServer27488/src/hibernate.cfg.xml` — PostgreSQL URL/username/password
- `EmailSender.java` (under `src/notification/`) — Gmail sender address and app password
- `MomoConfig.java` (client-side) — MTN MoMo sandbox subscription key, if you want to test payments

See [Security Notes](#security-notes) below before pushing any real credentials.

### 3. Run the server

Open `AirTicketingMgtSystemRMIServer27488` in NetBeans and run it (or `ant run` from that directory). This starts the RMI registry on port `5050` and binds all remote services. Keep it running.

### 4. Run the client

Open `AirTicketingMgtSystemRMIClient27488` in NetBeans and run it (or `ant run`). The `LoginForm` window will appear — log in with one of the accounts below.

## Default Accounts

Seeded via `air_ticketing_management_system_db.sql`:

| Username | Password    | Role  |
|----------|-------------|-------|
| `admin`  | `Admin@1234`| Admin |
| `agent`  | `Agent@1234`| Agent |

Alternatively, run `controller.AdminSeeder`'s `main()` on the server to create/reset an admin account (`admin` / `admin@1234`) directly, without the SQL script.

## Configuration

| Setting                  | Location                                             | Default                                                        |
|---------------------------|-------------------------------------------------------|-----------------------------------------------------------------|
| Database connection        | `AirTicketingMgtSystemRMIServer27488/src/hibernate.cfg.xml` | `jdbc:postgresql://localhost:5432/air_ticketing_management_system_db` |
| RMI registry host/port      | `Server.java` (server), `LoginForm`/`view` package (client) | `127.0.0.1:5050`                                                |
| ActiveMQ broker URL         | `notification/OtpNotificationProducer` / `Consumer`   | `tcp://localhost:61616`                                          |
| MoMo sandbox host           | `MomoConfig.java`                                     | `sandbox.momodeveloper.mtn.com`                                  |

## Security Notes

This project currently has a few hardcoded values that were fine for coursework but **must be externalized before any public or production use**:

- Database credentials are plaintext in `hibernate.cfg.xml`
- Gmail sender address and app password are hardcoded in `EmailSender.java`
- The MTN MoMo sandbox subscription key is hardcoded in `MomoConfig.java`

Recommended fix: move these into environment variables or a git-ignored `.properties` file loaded at startup, and rotate any credentials that were ever committed to source control.

## Roadmap Ideas

- [ ] Externalize secrets (DB, SMTP, MoMo) to environment/config files
- [ ] Replace vendored `dist/lib` jars with a Maven/Gradle build
- [ ] Add a shared `common` module so client/server stop duplicating model classes
- [ ] Add automated tests around DAO and service layers
- [ ] Add real UI screenshots to this README

## License

No license has been declared yet for this project. If you intend to open-source it, consider adding an [MIT](https://choosealicense.com/licenses/mit/) or similar license file.
