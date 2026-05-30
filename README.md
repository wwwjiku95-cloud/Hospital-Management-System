# 🏥 Hospital Management System

A modern Hospital Management System built using **Java Swing** and **MySQL**.

---

## ✨ Features

* Add New Patient
* Update Patient Details
* Patient Discharge
* Room Management
* Search Room
* Employee Information
* Department Information
* Ambulance Information
* Live Clock & Date
* Modern Dashboard UI

---

## 🛠 Technologies Used

* Java
* Java Swing
* MySQL
* JDBC
* IntelliJ IDEA

---

## 📂 Project Structure

```text
src/
 ├── hospital/management/system
 ├── icon
```

---

## ⚙️ How To Run

### 1. Clone Repository

```bash
git clone https://github.com/wwwjiku95-cloud/Hospital-Management-System.git
```

---

### 2. Open In IntelliJ IDEA

Open the project folder in IntelliJ IDEA.

---

### 3. Setup MySQL Database

Create database:

```sql
CREATE DATABASE hospital;
USE hospital;
```

---

### 4. Add MySQL Connector

Add:
mysql-connector-java.jar

Inside:

File → Project Structure → Libraries

---

### 5. Update Database Password

Open:

```text
conn.java
```

Update:

```java
DriverManager.getConnection(
    "jdbc:mysql:///hospital",
    "root",
    "YOUR_PASSWORD"
);
```

---

### 6. Run Project

Run:

```text
Login.java
```

OR

```text
Reception.java
```

---

## 📸 User Interface

* Modern Blue & White Theme
* Responsive Dashboard Layout
* Sidebar Navigation
* Clean Table Design

---

## 👨‍💻 Developed By

JIKU
