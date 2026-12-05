# 🎓 UStudent Dashboard

### A Smart University Student Management & Academic Dashboard

## 🌐 Live Demo

🚀 **Live Website:** https://ustudent-dashboard-1.onrender.com

| Component | URL |
|---|---|
| Live Application | https://ustudent-dashboard-1.onrender.com |
| Local Frontend | http://localhost:5173 |
| Local Backend | http://localhost:8080 |

The application is deployed on Render and can be accessed through the live website link above.

---

UStudent Dashboard is a full-stack web application designed to simplify university student academic management through a modern, interactive, and user-friendly interface.

The platform brings important academic information together in one place, helping students monitor their academic performance, track attendance, manage semester results, and access essential campus-related information.

The application combines a **React + TypeScript frontend** with a lightweight **Core Java HTTP server backend**, creating a full-stack solution without requiring heavyweight backend frameworks.

---

## 📌 Table of Contents

1. [Project Overview](#-project-overview)
2. [Objectives](#-project-objectives)
3. [Key Features](#-key-features)
4. [Technology Stack](#-technology-stack)
5. [System Architecture](#-system-architecture)
6. [Project Structure](#-project-structure)
7. [How It Works](#-how-it-works)
8. [Installation and Setup](#-installation-and-setup)
9. [Running the Application](#-running-the-application)
10. [Backend Architecture](#-backend-architecture)
11. [Frontend Architecture](#-frontend-architecture)
12. [Future Enhancements](#-future-enhancements)
13. [Learning Outcomes](#-learning-outcomes)
14. [Contributing](#-contributing)
15. [Author](#-author)

---

## 📖 Project Overview

Managing academic information across different university portals can be inconvenient for students. Information such as attendance, marks, semester performance, and academic records may be distributed across multiple platforms.

**UStudent Dashboard** aims to solve this problem by providing a centralized academic dashboard.

Students can access their academic information through a modern web interface while the Java backend handles HTTP requests and communication between the frontend and backend.

The application is developed using React, TypeScript, and Core Java, demonstrating how frontend and backend technologies can work together to build a complete web application.

### 🎯 Project Objectives

- Create a centralized platform for student academic information.
- Provide an interactive and responsive dashboard.
- Simplify attendance monitoring and academic performance tracking.
- Support SGPA and CGPA tracking.
- Establish communication between React frontend and Java backend.
- Demonstrate practical implementation of Java networking and HTTP server concepts.
- Build a lightweight backend without depending on heavyweight frameworks.

---

## ✨ Key Features

### 1. Student Dashboard
- Centralized academic dashboard.
- Organized presentation of student information.
- Easy navigation between different dashboard modules.
- Interactive user interface.

### 2. Attendance Management
- View student attendance information.
- Monitor attendance performance.
- Analyze attendance statistics.
- Identify attendance-related academic progress.

### 3. Academic Performance Tracking
- Access academic performance information.
- Monitor subject-wise academic records where available.
- Keep academic information organized.

### 4. SGPA and CGPA Tracking
- Track semester grade performance.
- Monitor cumulative academic performance.
- View academic progress through dashboard analytics.

### 5. Student Record Synchronization
- Frontend and backend communication through HTTP.
- Exchange student-related information between application components.
- Synchronize records through backend requests.

### 6. Campus Portal Modules
- Organized campus-related dashboard modules.
- Centralized navigation.
- Modular application structure for future expansion.

---

## 🛠️ Technology Stack

The project uses modern frontend technologies and a lightweight Java backend.

| Technology | Purpose |
|---|---|
| Java | Backend development |
| Core Java | Server-side programming |
| Java HTTP Server | HTTP request handling |
| React.js | Frontend development |
| TypeScript | Type-safe frontend development |
| JavaScript | Application logic |
| HTML5 | Web page structure |
| CSS3 | Styling and layout |
| Node.js | Frontend development environment |
| npm | Package management |
| Git & GitHub | Version control and project hosting |

### Backend Technologies

**Core Java HTTP Server (`com.sun.net.httpserver`)**

The backend uses Java's built-in HTTP server functionality to handle incoming HTTP requests and communicate with the frontend.

This approach avoids requiring external backend frameworks such as Spring Boot for the server implementation.

### Frontend Technologies

**React + TypeScript**

React is used to build reusable user interface components, while TypeScript helps improve code organization and type safety.

---

## 🏗️ System Architecture

The application follows a frontend-backend architecture.

```text
          STUDENT / USER
                |
                |
                v
       REACT FRONTEND
       (TypeScript)
                |
                |
          HTTP REQUESTS
                |
                v
       CORE JAVA BACKEND
       (HTTP SERVER)
                |
                |
         REQUEST HANDLING
                |
                v
       STUDENT DATA / LOGIC
                |
                |
         HTTP RESPONSE
                |
                v
       REACT FRONTEND
                |
                |
                v
       UPDATED DASHBOARD
```

### Architecture Explanation

**1. Frontend Layer**

The React frontend provides the user interface and displays student academic information.

**2. Communication Layer**

HTTP requests are used to exchange information between the frontend and Java backend.

**3. Backend Layer**

The Core Java HTTP server receives requests, processes application logic, and returns appropriate responses.

**4. Presentation Layer**

The frontend receives backend responses and updates the dashboard accordingly.

---

## 📂 Project Structure

The repository is organized into separate frontend and backend directories.

```text
UStudent-Dashboard/
│
├── backend/
│   └── Java backend source files
│
├── ustudent/
│   └── React + TypeScript frontend
│
├── package-lock.json
│
└── README.md
```

**backend/**

Contains the Core Java backend implementation, including the HTTP server and server-side application logic.

**ustudent/**

Contains the React and TypeScript frontend application, including UI components, application pages, and frontend configuration.

**package-lock.json**

Maintains the dependency version information managed through npm.

---

## ⚙️ Installation and Setup

Follow these steps to run the project on your local computer.

### Prerequisites

Make sure the following software is installed:

- Java Development Kit (JDK)
- Node.js
- npm
- Git
- Visual Studio Code (recommended)

Check the installed versions:

```bash
java -version
```

```bash
javac -version
```

```bash
node -v
```

```bash
npm -v
```

---

## 🚀 Running the Application

### Step 1: Clone the Repository

Open your terminal or VS Code terminal and execute:

```bash
git clone https://github.com/YasirMalik6739/UStudent-Dashboard.git
```

### Step 2: Open the Project

```bash
cd UStudent-Dashboard
```

Open the project in Visual Studio Code:

```bash
code .
```

### Step 3: Install Frontend Dependencies

Navigate to the frontend directory:

```bash
cd ustudent
```

Install the required packages:

```bash
npm install
```

### Step 4: Start the Frontend

```bash
npm run dev
```

Open the local development URL displayed in your terminal.

### Step 5: Start the Java Backend

Open another terminal window.

Navigate to the backend directory:

```bash
cd backend
```

Compile and run the Java backend using the project's actual entry-point class and source-file structure.

The backend uses Java's built-in HTTP server, so an additional server framework is not required.

**Note:** The exact Java compilation and execution commands depend on the backend source-file organization and main server class.

### Step 6: Connect Frontend and Backend

Make sure the frontend API configuration points to the correct Java backend address and port.

Once both applications are running, the frontend can communicate with the backend through HTTP requests.

---

## 🔧 Backend Architecture

The backend is developed using Core Java and the built-in HTTP server.

Main responsibilities include:

- Starting and managing the HTTP server.
- Receiving frontend HTTP requests.
- Processing student-related application requests.
- Handling backend application logic.
- Returning responses to the frontend.
- Supporting communication between frontend and backend modules.

Using Core Java helps demonstrate fundamental backend development concepts without depending on large frameworks.

---

## 🎨 Frontend Architecture

The frontend is developed using React and TypeScript.

Its main responsibilities include:

- Rendering the student dashboard.
- Displaying academic information.
- Managing frontend application state.
- Organizing reusable UI components.
- Sending requests to the Java backend.
- Displaying backend responses.

The modular frontend structure makes the application easier to maintain and extend.

---

## 🔮 Future Enhancements

The project can be extended with additional functionality in future versions.

Potential improvements include:

- Secure student authentication and authorization.
- Dedicated administrator dashboard.
- Advanced attendance analytics.
- Semester-wise academic reports.
- Downloadable academic performance reports.
- Improved mobile responsiveness.
- Notifications for attendance and academic updates.
- Database integration for persistent student records.
- Role-based access control.
- Deployment on a cloud hosting platform.

---

## 🎓 Learning Outcomes

Developing this project provides practical experience in:

1. Object-oriented programming using Java.
2. Core Java networking concepts.
3. HTTP server development.
4. Frontend development using React.
5. TypeScript and component-based architecture.
6. Frontend-backend integration.
7. HTTP request and response handling.
8. Git and GitHub version control.
9. Full-stack application development.
10. Software architecture and modular programming.

---

## 🤝 Contributing

Contributions, suggestions, and improvements are welcome!

To contribute:

1. Fork this repository.
2. Create a new branch.

```bash
git checkout -b feature/your-feature-name
```

3. Make your changes.
4. Commit your changes.

```bash
git commit -m "Add: your feature description"
```

5. Push your branch.

```bash
git push origin feature/your-feature-name
```

6. Open a Pull Request.

---

## 👨‍💻 Author

**Yasir Malik**

B.Tech Computer Science Engineering | AI & ML

GitHub: [@YasirMalik6739](https://github.com/YasirMalik6739)

Project Repository: [UStudent-Dashboard](https://github.com/YasirMalik6739/UStudent-Dashboard)

---

## 📄 License

This project is available for educational and learning purposes.

If you intend to distribute or reuse this project, please add an appropriate open-source license to the repository.

---

### ⭐ Support

If you find this project interesting or useful, consider giving the repository a **Star ⭐** on GitHub.

Thank you for visiting **UStudent Dashboard!**

*Building smarter academic experiences through technology.* 🚀
