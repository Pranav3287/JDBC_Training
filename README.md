# JDBC Training ☕️ 💾

A dedicated repository for practicing and mastering Java Database Connectivity (JDBC). This project contains various Java programs demonstrating how to connect a Java application to a relational database and execute standard queries.

## 🛠️ Technologies & Tools Used
* **Language:** Java (JDK 24)
* **Database:** MySQL Server & MySQL Workbench
* **IDE:** Eclipse / Spring Tool Suite (STS)
* **Driver:** MySQL Connector/J

## 📚 Topics Covered
As this training project grows, it will include examples of:
* Establishing a secure connection to a MySQL database.
* Executing basic **CRUD** operations:
  * **C**reate (INSERT statements)
  * **R**ead (SELECT statements and `ResultSet` handling)
  * **U**pdate (UPDATE statements)
  * **D**elete (DELETE statements)
* Using `PreparedStatement` to prevent SQL injection.
* Handling `SQLException` and managing database resources securely.

## 🚀 Getting Started

### Prerequisites
To run the code in this repository on your local machine, you will need:
1. Java Development Kit (JDK) installed.
2. MySQL Server running locally.
3. The `mysql-connector-java.jar` file added to your Eclipse Build Path.

### Database Setup
Before running the Java files, ensure you have created the local database in MySQL Workbench. You will also need to update the connection credentials in the Java code to match your local setup:
```java
String url = "jdbc:mysql://localhost:3306/sitj2";
String user = "root";
String password = "********";
