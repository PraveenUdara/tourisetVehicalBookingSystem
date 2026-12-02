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
