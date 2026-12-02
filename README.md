# 🚐 Tourist Vehicle Booking System

**Tourist Vehicle Booking System** is a Java-based web application for managing tourist vehicle reservations. It provides an administrative dashboard to create, view, update, and delete vehicle bookings while recording customer contact details, vehicle types, booking schedules, and travel routes.

---

### 🎯 Purpose

This project demonstrates a complete MVC-based Java web application built with **JSP, Java Servlets, JDBC, and MySQL**. It serves as:
- 🏢 A lightweight tourism booking management system
- 🎓 A reference architecture for college/university Java web projects
- 📚 A practical implementation of Servlet, JSP, JDBC, Bootstrap, and MySQL integration

---

### ✨ Key Features

- ➕ **Create Bookings:** Add new reservations by selecting available vehicles, start/destination locations, customer email, mobile number, date, and time.
- 📋 **Admin Dashboard:** View all active booking records in a clean, responsive table.
- ✏️ **Update & Delete:** Modify existing reservation details or remove bookings directly from the dashboard.
- 🛡️ **Secure Database Operations:** Uses parameterized SQL (`PreparedStatement`) to prevent SQL injection.
- 🔐 **Environment-Based Config:** Configures MySQL database credentials safely through environment variables.

---

### 🛠️ Technologies Used

**Backend & Database**
- ☕ **Java 11** — Application business logic
- ⚙️ **Java Servlet API** — HTTP request and response handling
- 📄 **JSP** — Dynamic server-side web pages
- 🔌 **JDBC** — Database connectivity with MySQL
- 🗄️ **MySQL** — Persistent storage for bookings, vehicles, and locations

**Frontend**
- 🌐 **HTML5 & CSS3** — Page structure and styling
- 🎨 **Bootstrap** — Responsive admin dashboard layout
- ⚡ **JavaScript & jQuery** — Client-side interactivity and validation

**Server, Build & Tools**
- 🐱 **Apache Tomcat** — Java web application server
- 📦 **Maven** — Dependency management and WAR packaging
- 🌿 **Git & GitHub** — Version control and source hosting
- 💻 **Eclipse** — Java IDE

---

### 📁 Project Structure

```text
vehicle-booking-system/
├── src/
│   └── main/
│       ├── java/
│       │   ├── com/booking/controller/   # Servlets (e.g., AddBookingServelet)
│       │   ├── com/booking/dao/          # DAO classes for JDBC queries (BookingDao)
│       │   ├── com/booking/model/        # POJO / Model classes
│       │   └── com/booking/util/         # DBConnect MySQL connection helper
│       └── webapp/
│           ├── WEB-INF/                  # web.xml deployment descriptor
│           ├── css/ & js/                # Bootstrap, custom styles, and jQuery scripts
│           └── *.jsp                     # Admin dashboard, add/edit booking pages
├── pom.xml                               # Maven dependencies and WAR build config
└── target/
    └── vehiclebookingsystem.war          # Packaged deployable WAR archive

### 🔄 System Workflow

1. **Open Booking Page:** The administrator opens the add-booking page.
2. **Load Options:** The JSP page loads vehicle and location options from MySQL.
3. **Enter Details:** The administrator enters the booking details.
4. **Submit Form:** The browser sends a `POST` request to `AddBookingServelet`.
5. **Validate Input:** The servlet validates the submitted values.
6. **Execute Query:** `BookingDao` sends a parameterized JDBC query to MySQL.
7. **Confirm & Redirect:** The system stores the booking and redirects to the booking page with a status message.
8. **Load Dashboard:** The dashboard loads all bookings using JDBC.
9. **Manage Records:** The administrator can update or delete a booking.
10. **Update Database:** The servlet or DAO processes the request and updates the database.

---

### 🗄️ Database Tables

#### `booking`
Stores booking information:
- **Booking ID**
- **Customer email**
- **Customer mobile number**
- **Booking date**
- **Booking time**
- **Start location**
- **End location**
- **Vehicle type**
- **Created date**

#### `vehicle`
Stores available vehicle types:
- **Vehicle ID**
- **Vehicle name**

#### `locations`
Stores travel locations:
- **Location ID**
- **Location name**

---

### 🏗️ Main Application Components

- 🖥️ **JSP pages** provide the user interface.
- 🚦 **Servlets** handle browser requests and redirects.
- 🗃️ **DAO classes** execute database operations.
- 🧩 **Model classes** represent application data.
- 🔗 **`DBConnect`** creates MySQL database connections.
- 🎨 **Bootstrap** provides the responsive dashboard interface.
- 📦 **Maven** creates a deployable WAR file.

---

### 🚀 Build and Deployment Pipeline

1. **Develop:** Source code is developed in Eclipse or another Java IDE.
2. **Resolve Dependencies:** Maven resolves Java, Servlet, JSTL, and MySQL dependencies.
3. **Compile:** Java source files are compiled.
4. **Package Assets:** JSP, CSS, JavaScript, and images are packaged.
5. **Build WAR:** Maven creates `target/vehiclebookingsystem.war`.
6. **Deploy:** The WAR file is deployed to Apache Tomcat.
7. **Serve:** Tomcat serves the application through a browser.
8. **Persist Data:** MySQL stores persistent booking data.
