# UStudent Dashboard

**UStudent Dashboard** is a full-stack University Student Portal and Academic Analytics platform designed to centralize student records, attendance tracking, semester performance (SGPA/CGPA), schedules, and campus services into a single responsive web application.

It pairs a modern **React + TypeScript** single-page frontend with a lightweight, zero-dependency **Core Java (JDK)** HTTP server backend.

---

## Table of Contents
- [Key Features in Detail](#key-features-in-detail)
- [Core Java Concepts & Backend Architecture](#core-java-concepts--backend-architecture)
- [Technology Stack](#technology-stack)
- [Project Folder Structure](#project-folder-structure)
- [Getting Started](#getting-started)
- [REST API Endpoints](#rest-api-endpoints)
- [Author](#author)

---

## Key Features in Detail

### 1. Dynamic Academic Overview (`DashboardPage`)
* **Live Backend Synchronization:** Automatically fetches real-time student records from the Core Java server via an asynchronous API bridge (`services/javaApi.ts`), dynamically populating the student profile header while maintaining a seamless fallback to local mock data if the backend server is offline.
* **Academic KPI Stat Cards:** Displays key metrics at a glance, including Overall Attendance percentage, Present vs. Total class sessions, Cumulative CGPA, Latest Completed Semester SGPA, and Upcoming Campus Events.
* **Interactive Data Visualizations:** Uses responsive charts to render attendance status breakdowns (`Present`, `Absent`, `Excused`) and semester-over-semester SGPA performance trends.

### 2. Granular Attendance Tracking (`AttendancePage` & `AttendanceDetailPage`)
* **Subject-Wise Breakdown:** Tracks attendance percentages across individual courses so students can monitor eligibility thresholds.
* **Timeframe Filtering:** Allows switching between `This Month`, `Last Month`, and `This Semester` to analyze attendance consistency over time.
* **Status Distribution:** Calculates exact counts and percentages for present, absent, and excused sessions.

### 3. Academic Results & Grade Analytics (`ResultsPage`)
* **Semester-Wise History:** Organizes completed semester results, credit scores, and SGPA milestones.
* **Cumulative CGPA Monitoring:** Tracks overall academic progression across semesters with visual trend indicators.

### 4. Comprehensive Campus Modules
* **Academic Calendar (`CalendarPage`):** Displays upcoming exams, assignment deadlines, holidays, and university events.
* **Fee & Payment Portal (`PaymentsPage`):** Tracks tuition fee status, payment history, and pending dues.
* **Student Profile & Settings (`ProfilePage` & `SettingsPage`):** Manages student enrollment metadata (admission ID, degree specialization, branch) and application preferences.
* **Messages & Campus Discovery (`MessagesPage` & `ExplorePage`):** Centralizes academic notices, faculty messages, and campus resources, alongside a dedicated authentication view (`LoginPage`).

### 5. Zero-Dependency Core Java REST Server (`StudentServer.java`)
* **Lightweight HTTP API:** Runs on `localhost:8080` using standard JDK networking libraries without requiring external frameworks like Spring Boot or Tomcat.
* **Cross-Origin Resource Sharing (CORS):** Configured with `Access-Control-Allow-Origin` and preflight `OPTIONS` request handling to communicate smoothly with the React Vite server.
* **Dynamic Record Management:** Supports `GET` requests to retrieve all student records as JSON and `POST` requests to register new students in memory.

---

## Core Java Concepts & Backend Architecture

The backend (`backend/StudentServer.java`) is engineered strictly using standard **Java SE** libraries to demonstrate core programming fundamentals:

* **Object-Oriented Programming (OOP):**
  * **Encapsulation:** The `Student` model class secures fields (`id`, `name`, `course`, `attendance`, `cgpa`) using `private` access modifiers, initializes state through a parameterized constructor, and exposes a `toJson()` method for clean JSON serialization.
  * **Interfaces & Polymorphism:** `StudentHandler` implements `com.sun.net.httpserver.HttpHandler`, overriding the `handle(HttpExchange)` method to route and process HTTP requests.
* **Java Collections Framework:**
  * Uses `java.util.List` and `ArrayList<Student>` for dynamic, in-memory storage, traversal, and insertion of student records.
* **Built-in Networking (`com.sun.net.httpserver`):**
  * Uses `HttpServer.create(new InetSocketAddress(8080), 0)` to bind a local TCP socket and map the `/api/students` endpoint.
* **Java I/O Streams & Character Encoding:**
  * Reads incoming HTTP `POST` request payloads via `InputStream.readAllBytes()` and writes UTF-8 encoded JSON responses via `OutputStream`.
* **String Manipulation & Custom Parsing:**
  * Constructs JSON arrays efficiently with `StringBuilder` and parses incoming JSON key-value pairs without third-party libraries using index-based `String` slicing (`extractValue`).
* **Exception Handling & Resource Management:**
  * Handles network and stream errors using `IOException` declarations and `try-with-resources` blocks to ensure response streams close safely.

---

## Technology Stack

| Layer | Technologies | Role & Usage |
| :--- | :--- | :--- |
| **Frontend Framework** | React 18, TypeScript, Vite | Component-driven UI architecture, static type safety, and fast bundling |
| **Styling & UI Icons** | Tailwind CSS, Lucide React | Responsive utility-first styling, custom dark/light cards, and vector icons |
| **Charts & Date Utilities** | Recharts, `date-fns` | Interactive pie/line charts for attendance & SGPA trends and date formatting |
| **Routing & State** | React Router DOM, React Hooks (`useState`, `useEffect`, `useMemo`) | Client-side multi-page navigation and optimized state/memoized calculations |
| **Backend Server** | Core Java (JDK `com.sun.net.httpserver`) | Pure Java HTTP server, OOP data modeling, and REST API endpoints |
| **API Integration** | Browser Fetch API (`src/services/javaApi.ts`) | Asynchronous HTTP `GET` and `POST` communication between React and Java |

---

## Project Folder Structure

```text
UStudent-Dashboard/
├── backend/
│   └── StudentServer.java              # Core Java HTTP Server, Student model & REST API
├── ustudent/
│   ├── src/
│   │   ├── app/
│   │   │   └── App.tsx                 # Root routing and navigation layout
│   │   ├── components/
│   │   │   └── ui/                     # Reusable Button, Card, and StatCard components
│   │   ├── config/                     # Application configuration
│   │   ├── data/                       # Structured fallback academic datasets
│   │   ├── features/                   # Modular feature components
│   │   ├── hooks/                      # Custom React hooks
│   │   ├── lib/                        # Helper utilities
│   │   ├── pages/                      # Dashboard, Attendance, Results, Calendar, Payments, Profile, etc.
│   │   ├── services/
│   │   │   ├── index.ts                # Local academic service layer
│   │   │   └── javaApi.ts              # Fetch client connecting frontend to Core Java backend
│   │   ├── styles/                     # Global CSS and Tailwind configuration
│   │   ├── types/                      # TypeScript type definitions
│   │   └── main.tsx                    # Application entry point
│   ├── index.html
│   ├── package.json
│   ├── tailwind.config.js
│   ├── tsconfig.json
│   └── vite.config.ts
└── README.md
