# 🎬 VistaCinema — Cinema Ticketing System

A desktop cinema ticketing application built with **Java Swing (NetBeans GUI Builder)** and **MySQL**. Customers can browse the movie catalog, watch trailers, pick seats, and book tickets in real time; admins manage the catalog, review every booking, and export printable monthly reports.

Built as the final project (UAS) for the **PBO — Pemrograman Berorientasi Objek (Object-Oriented Programming)** course.

---

## ✨ Features

- **Movie Catalog** — movie posters, genre, rating, runtime, content rating, ticket price, and description
- **Watch Trailers** — opens the official YouTube trailer for each movie
- **Real-Time Seat Selection** — 4 rows × 10 seats per screen; already-reserved seats are locked
- **Ticket Booking** — choose a date and showtime, auto-generated total, printable invoice
- **My Bookings** — personal booking history with month/year filtering and search
- **Admin Dashboard** — full user management (add / update / delete)
- **Manage Movies** — add, edit, and delete movies with poster upload
- **Monthly Reports** — filter bookings by month/year and export a PDF report via **JasperReports**

---

## 🖥️ Demo

| | |
|---|---|
| ![Login](screenshots/login.png) | ![Register](screenshots/register.png) |
| ![Admin — Dashboard](screenshots/admin_page.png) | ![Admin — Bookings](screenshots/admin_view_bookings.png) |
| ![Admin — Monthly Report](screenshots/admin_monthly_report.png) | ![Admin — Manage Movies](screenshots/admin_manage_movies.png) |
| ![Admin — Edit Movie](screenshots/admin_edit_movie.png) | ![User — Movie List](screenshots/user_movies.png) |
| ![User — Select Seat](screenshots/user_select_seat.png) | ![User — Invoice](screenshots/user_invoice.png) |
| ![User — My Bookings](screenshots/user_my_bookings.png) | |

---

## 🛠️ Built With

- [Java Swing](https://docs.oracle.com/javase/tutorial/uiswing/) — desktop GUI
- [Apache NetBeans](https://netbeans.apache.org/) — IDE & GUI Builder (`*.form` designer files)
- [MySQL](https://www.mysql.com/) — database (Connector/J driver)
- [JasperReports](https://community.jaspersoft.com/project/jasperreports-library) — PDF report generation
- [iTextPDF](https://github.com/itext/itext5) — PDF export for JasperReports
- [JCalendar](https://www.toedter.com/en/jcalendar/) — date picker component

---

## 🚀 Getting Started

Follow these steps **from zero** to get the app running on your own machine.

### Prerequisites

- **Apache NetBeans 21+** (a JDK is bundled with the NetBeans download — easiest option)
- **MySQL** — either [MySQL Community Server](https://dev.mysql.com/downloads/mysql/) or [XAMPP](https://www.apachefriends.org/) (recommended for beginners)
- A text editor / browser (for downloading the library JARs)

---

### Step 1 — Install Apache NetBeans

1. Go to https://netbeans.apache.org/front/download/index.html
2. Download the Windows installer (it bundles a JDK, so you don't need a separate one).
3. Run the installer and use the default settings.
4. If you already have your own JDK 21+ installed, NetBeans will pick it up automatically (**Tools → Java Platforms** to check).

> The project is configured for **Java 21** (`javac.source=21`), but any newer JDK (e.g. 24) works fine.

### Step 2 — Install MySQL (choose one)

**Option A — XAMPP (easiest):**
1. Download XAMPP from https://www.apachefriends.org/
2. Install it and open the **XAMPP Control Panel**.
3. Click **Start** next to **MySQL** (it runs on port `3306`).
4. Open http://localhost/phpmyadmin to manage the database in a browser.

**Option B — MySQL Community Server:**
1. Download from https://dev.mysql.com/downloads/mysql/
2. Install with default settings and remember the **root password** you set.
3. MySQL usually runs on port `3306` (networking must be enabled).

### Step 3 — Import the database

Open your MySQL client (phpMyAdmin or the `mysql` command line) and import `DATABASE/vistacinema.sql`:

```bash
mysql -u root -p < DATABASE/vistacinema.sql
```

In **phpMyAdmin**: click **Import** → choose the file → **Go**.

This creates the `vistacinema` database with tables `users`, `roles`, `movies`, `booked_movie`, and `bookings`. The database ships **empty** — no sample users or movies — so nothing in this repo is tied to anyone's personal data. You create your own movies and accounts from the app (see *First run* below).

### Step 4 — Download the libraries

Create a folder named **`lib`** at the project root (next to `README.md`) and download these JARs into it — keep the **exact filenames**, because the NetBeans project resolves them by name:

| JAR | Version | Download link |
|---|---|---|
| mysql-connector-j | 8.4.0 | https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/8.4.0/mysql-connector-j-8.4.0.jar |
| jcalendar | 1.4 | https://repo1.maven.org/maven2/com/toedter/jcalendar/1.4/jcalendar-1.4.jar |
| jasperreports | 6.20.0 | https://repo1.maven.org/maven2/net/sf/jasperreports/jasperreports/6.20.0/jasperreports-6.20.0.jar |
| commons-beanutils | 1.9.4 | https://repo1.maven.org/maven2/commons-beanutils/commons-beanutils/1.9.4/commons-beanutils-1.9.4.jar |
| commons-collections4 | 4.4 | https://repo1.maven.org/maven2/org/apache/commons/commons-collections4/4.4/commons-collections4-4.4.jar |
| commons-digester | 2.1 | https://repo1.maven.org/maven2/commons-digester/commons-digester/2.1/commons-digester-2.1.jar |
| commons-logging | 1.2 | https://repo1.maven.org/maven2/commons-logging/commons-logging/1.2/commons-logging-1.2.jar |
| groovy | 3.0.9 | https://repo1.maven.org/maven2/org/apache/groovy/groovy/3.0.9/groovy-3.0.9.jar |
| itextpdf | 5.5.13.2 | https://repo1.maven.org/maven2/com/itextpdf/itextpdf/5.5.13.2/itextpdf-5.5.13.2.jar |
| **AbsoluteLayout** | — | Not on Maven — NetBeans ships it. Copy `<NetBeans install>\java\modules\ext\AbsoluteLayout.jar` into `lib` |

> **Already downloaded?** The JARs are git-ignored (the repository stays lightweight). If you cloned this repo, just do this step once.

### Step 5 — Open the project in NetBeans

1. Start NetBeans.
2. **File → Open Project…** and select the **`VistaCinema`** folder (the one containing `nbproject`).
3. NetBeans shows the project **`VistaCinema`** in the Projects window.

### Step 6 — Configure the database connection

The app reads its database settings from `config/db.properties`. Copy the template and fill in your MySQL values:

```bash
copy config\db.properties.example config\db.properties
```

Then edit `config/db.properties`:

```properties
db.host=localhost
db.port=3306
db.name=vistacinema
db.username=root
db.password=YOUR_PASSWORD
```

> `config/db.properties` is git-ignored, so your credentials are never committed. If the file is missing, the app falls back to `localhost:3306 / root` with an empty password and logs a warning.

### Step 7 — Build & Run

1. **Run → Clean and Build Project** (`Shift+F11`). The build must finish with `BUILD SUCCESSFUL` and no errors.
2. **Run → Run Project** (`F6`). The login window opens. The main class is `vistacinema.Login`.

> The monthly-report **Print** button loads `Report/Transaction.jasper` from the classpath, so it works no matter which folder you run the project from.

### Optional — run the automated tests

The project ships with a small self-test suite (no JUnit, no extra downloads). Run it from a terminal in the project folder:

```bash
ant verify
```

It checks password hashing and input validation and prints `ALL TESTS PASSED`.

---

## 🎮 How to Use

### As a customer
1. Log in (or **Register** a new account — they get the *user* role automatically).
2. Browse the catalog, click **Watch Trailer**, then **Buy Tickets** on a movie.
3. Pick a **date** and **showtime**, then tap the seats you want (green = yours, red = taken).
4. Click **Confirm** → your invoice is generated.
5. Use **My Bookings** to review your history and reopen any invoice.

### As an admin
1. Log in with your admin account (see *First run* below).
2. **Movies** — manage the catalog (add / edit / delete, upload posters).
3. **Bookings** — view every booking, filter by month/year, search, and **PRINT** the monthly report.
4. **Users** — manage user accounts (add / update / delete, change roles).

### First run — create your own accounts

The database starts empty, so there are no pre-existing accounts. To get started:

1. Open the app and click **Register** to create a normal *user* account (any email/password).
2. To manage the cinema as an **admin**, promote your account once from MySQL:
   ```sql
   UPDATE vistacinema.users SET role_id = 1 WHERE email = 'your@email.com';
   ```
3. Log out and log back in — you now see the **Users**, **Movies**, and **Bookings** tabs.
4. In **Movies**, add your first movie (title, genre, rating, price, screen, YouTube URL, poster) before booking tickets.

> Roles: `role_id = 1` is **admin**, `role_id = 2` is **user**. Admins can also create user accounts directly from the **Users** tab.

---

## 📂 Project Structure

```
VistaCinema/
├── src/                          # Java sources
│   ├── vistacinema/              # Application code (package vistacinema)
│   │   ├── Login.java            # Main class — entry point
│   │   ├── Register.java         # Registration (validates + hashes passwords)
│   │   ├── Admin.java            # Admin dashboard (users, movies, bookings, report)
│   │   ├── Movie.java            # Customer movie catalog + My Bookings
│   │   ├── BookTicket.java       # Seat selection & booking
│   │   ├── Invoice.java          # Ticket invoice
│   │   ├── UpdateMovie.java      # Edit movie form
│   │   ├── Connectdb.java        # Reads config/db.properties
│   │   ├── PasswordUtil.java     # SHA-256 + salt hashing (no external libs)
│   │   └── ValidationUtil.java   # Email / password validation
│   ├── Icon/                     # UI icons
│   └── Report/                   # JasperReports monthly report (Transaction.jrxml)
├── test/
│   └── vistacinema/SelfTest.java # Automated self-tests (run with: ant verify)
├── config/
│   └── db.properties.example     # Template — copy to db.properties (git-ignored)
├── nbproject/                    # NetBeans project configuration
├── DATABASE/
│   └── vistacinema.sql           # Schema only — no sample data
├── lib/                          # Third-party JARs (download, see Step 4)
├── screenshots/                  # App screenshots
├── build.xml                     # NetBeans Ant build script
├── LICENSE
└── README.md
```

---

## 🔒 Security Notes

This is an **educational project** — some things are simplified on purpose and should not be copied into a real production service:

- Passwords are hashed with **SHA-256 + a random salt** (`PasswordUtil`) before being stored — no plain-text passwords.
- Database credentials live in `config/db.properties`, which is **git-ignored** and never committed; the template `db.properties.example` is committed instead.
- All SQL uses `PreparedStatement` (no SQL injection), and the admin dashboard never displays stored passwords.
- The database ships **empty** — no sample users, movies, or bookings. Everyone creates their own accounts and content.

For a real deployment you would additionally use a slow KDF such as **bcrypt/Argon2**, an env-var or secret-managed config, HTTPS, rate limiting, and an automated CI test pipeline (this repo's `ant verify` covers the pure-logic helpers).

---

## 📝 License

This project is licensed under the MIT License — see the [LICENSE](LICENSE) file for details.

## 👤 Author

**Melvin** ([@CodeMelvin](https://github.com/CodeMelvin))
