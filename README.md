# 🏥 Hospital Management System

A comprehensive desktop application built with Java Swing and AWT for managing hospital operations including patient registration, room management, employee information, and discharge processing.

## 📋 Description

The Hospital Management System is a desktop-based application designed to streamline hospital administrative tasks. It provides a user-friendly interface for managing patient admissions, room assignments, employee records, ambulance services, and patient discharge procedures. The system uses MySQL database for data persistence and offers a complete solution for small to medium-sized healthcare facilities.

## 🛠️ Tech Stack

- **Language**: Java 21
- **GUI Framework**: Java Swing & AWT
- **Database**: MySQL 8.0
- **Build Tool**: Maven
- **Database Driver**: MySQL Connector/J 8.0.28
- **IDE**: Compatible with any Java IDE (IntelliJ IDEA, Eclipse, NetBeans)

## ✨ Features

### Core Modules
- 🔐 **User Authentication** - Secure login system with credential validation
- 👥 **Patient Management** - Complete patient registration and information tracking
- 🏠 **Room Management** - Room availability tracking and assignment
- 👨‍⚕️ **Employee Information** - Staff and doctor details management
- 🚑 **Ambulance Services** - Ambulance availability and location tracking
- 📋 **Department Management** - Hospital department organization
- 💳 **Patient Discharge** - Automated discharge process with room updates
- 🔍 **Patient Search** - Quick patient information retrieval
- 📊 **Data Visualization** - Tabular data display for all modules

### Key Functionalities
- Real-time database operations
- Intuitive graphical user interface
- Data validation and error handling
- Responsive design with modern UI elements
- Cross-platform compatibility

## 🖼️ Screenshots

### Login Interface
![Login Screen](src/main/resources/icon/login.png)

### Main Dashboard
![Reception Dashboard](src/main/resources/icon/dr.png)

### Patient Registration
![Patient Form](src/main/resources/icon/patient.png)

### Room Management
![Room Interface](src/main/resources/icon/room.png)

### Ambulance Services
![Ambulance Details](src/main/resources/icon/amb.png)

## 🚀 Installation

### Prerequisites
- Java Development Kit (JDK) 21 or higher
- MySQL Server 8.0 or higher
- Maven 3.6+ (optional, for dependency management)

### Step-by-Step Setup

1. **Clone the Repository**
   ```bash
   git clone https://github.com/yourusername/HospitalManagementSystem.git
   cd HospitalManagementSystem
   ```

2. **Database Setup**
   ```sql
   -- Create database
   CREATE DATABASE hospital_management;
   USE hospital_management;
   
   -- Create required tables (basic structure)
   CREATE TABLE login (
       ID VARCHAR(50) PRIMARY KEY,
       PW VARCHAR(50) NOT NULL
   );
   
   CREATE TABLE patient_info (
       number VARCHAR(50) PRIMARY KEY,
       name VARCHAR(100),
       gender VARCHAR(10),
       disease VARCHAR(100),
       room_no VARCHAR(10),
       checkin_date DATETIME
   );
   
   CREATE TABLE room (
       room_no VARCHAR(10) PRIMARY KEY,
       availability VARCHAR(20),
       price DECIMAL(10,2),
       room_type VARCHAR(50)
   );
   
   CREATE TABLE ambulance (
       id INT PRIMARY KEY AUTO_INCREMENT,
       name VARCHAR(100),
       gender VARCHAR(10),
       car_name VARCHAR(100),
       availability VARCHAR(20),
       location VARCHAR(200)
   );
   ```

3. **Configure Database Connection**
   - Update database credentials in `src/main/java/com/hospitalMS/DBConnection.java`
   - Modify the connection string if needed:
   ```java
   connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital_management", "your_username", "your_password");
   ```

4. **Compile and Run**
   ```bash
   # Compile the project
   javac -cp "lib/*" src/main/java/com/hospitalMS/*.java
   
   # Run the application
   java -cp "lib/*:src/main/java" com.hospitalMS.Login
   ```

## 💻 Usage

### Starting the Application
1. Run the `Login.java` class
2. Enter valid credentials (configured in the database)
3. Access the main reception dashboard

### Expected Inputs
- **Login**: Username and password from the `login` table
- **Patient Registration**: Patient ID, name, gender, disease, room assignment
- **Room Management**: Room number, availability status, pricing
- **Employee Management**: Staff details and department assignments
- **Discharge Process**: Patient ID for discharge processing

### Navigation
- Use the main dashboard buttons to access different modules
- Each module provides a "Back" button to return to the main dashboard
- Data is automatically saved to the MySQL database

## 🗄️ Database Schema

### Core Tables

| Table | Description | Key Fields |
|-------|-------------|------------|
| `login` | User authentication | ID, PW |
| `patient_info` | Patient records | number, name, gender, disease, room_no, checkin_date |
| `room` | Room management | room_no, availability, price, room_type |
| `ambulance` | Ambulance services | id, name, gender, car_name, availability, location |
| `employees` | Staff information | employee_id, name, department, position |
| `departments` | Department details | dept_id, dept_name, description |

### Relationships
- `patient_info.room_no` → `room.room_no`
- `employees.department` → `departments.dept_id`

## 🤝 Contributing

We welcome contributions to improve the Hospital Management System! Here's how you can help:

### How to Contribute
1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

### Areas for Improvement
- Enhanced UI/UX design
- Additional reporting features
- Mobile application version
- API integration capabilities
- Advanced search and filtering
- Data export functionality

### Code Style Guidelines
- Follow Java naming conventions
- Add comments for complex logic
- Maintain consistent indentation
- Include error handling for database operations

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

```
MIT License

Copyright (c) 2024 Hospital Management System

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

## 📞 Support

For support and questions:
- Create an issue in the GitHub repository
- Contact the development team
- Check the documentation for common solutions

---

**Note**: This system is designed for educational and small-scale hospital management purposes. For production use in large healthcare facilities, additional security measures, compliance features, and scalability considerations should be implemented. 