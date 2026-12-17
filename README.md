\# Student Management System



A console-based Student Management System developed using Java, JDBC, and MySQL. This project allows users to manage student records through CRUD operations with input validation and database connectivity.



\## Features



\- Add new student records.

\- Display all student records.

\- Search students by ID.

\- Update existing student details.

\- Delete student records.

\- Validate student age, name, and email.

\- Handle database exceptions.

\- Store and retrieve data using MySQL.



\## Technologies Used



\- \*\*Programming Language:\*\* Java

\- \*\*Database:\*\* MySQL

\- \*\*Database Connectivity:\*\* JDBC

\- \*\*Build Tool:\*\* Apache Maven

\- \*\*Testing Framework:\*\* JUnit 5

\- \*\*Version Control:\*\* Git and GitHub



\## Project Structure



```text

StudentManagementSystem/

├── src/

│   ├── main/

│   │   └── java/

│   │       └── com/Practice/

│   │           ├── Main.java

│   │           ├── DBconnection.java

│   │           ├── Student\_cls.java

│   │           ├── Student\_Dao.java

│   │           └── StudentValidater.java

│   └── test/

│       └── java/

│           └── com/Practice/

│               └── StudentValidaterTest.java

├── db.properties.example

├── .gitignore

├── pom.xml

└── README.md

```



\## Prerequisites



Make sure you have installed:



\- Java JDK 17 or later

\- Apache Maven

\- MySQL Server

\- Git



\## Database Setup



1\. Open MySQL.

2\. Create the database:



```sql

CREATE DATABASE jdbc\_Practice;

```



3\. Create the student table:



```sql

USE jdbc\_Practice;



CREATE TABLE student\_cls (

&#x20;   id INT PRIMARY KEY,

&#x20;   age INT,

&#x20;   name VARCHAR(100),

&#x20;   email VARCHAR(100),

&#x20;   course VARCHAR(100)

);

```



\## Configuration



1\. Clone this repository:



```bash

git clone https://github.com/VarshaAgaldhivity328/StudentManagementSystem\_328.git

```



2\. Navigate to the project directory:



```bash

cd StudentManagementSystem\_328

```



3\. Copy `db.properties.example` and rename the copy to `db.properties`.



4\. Update `db.properties` with your own MySQL credentials:



```properties

db.url=jdbc:mysql://localhost:3306/jdbc\_Practice

db.username=YOUR\_MYSQL\_USERNAME

db.password=YOUR\_MYSQL\_PASSWORD

```



\*\*Note:\*\* Never upload your actual database credentials to GitHub.



\## Run the Project



Compile the project:



```bash

mvn compile

```



Run the JUnit tests:



```bash

mvn test

```



Run the application using your IDE by executing `Main.java`.



\## Testing



JUnit 5 is used to test student validation functionality, including:



\- Age validation

\- Name validation

\- Email validation



Run all tests using:



```bash

mvn test

```



\## Future Enhancements



\- Add a graphical user interface.

\- Implement role-based authentication.

\- Add pagination for student records.

\- Integrate Spring Boot REST APIs.



\## Author



\*\*Varsha Agaldhivity\*\*



B.Tech – Computer Science and Engineering



\[GitHub Profile](https://github.com/VarshaAgaldhivity328)



