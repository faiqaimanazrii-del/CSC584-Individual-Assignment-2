# CSC584 Individual Assignment 2 - Profile Management System

## Student Information
- Name: Muhammad Faiq Aiman bin Azri
- Student ID: 2026129949
- Programme: CS230

## Project Description
A Profile Management System built with HTML, CSS, Java Servlets, JSP, JavaBean and JDBC. Users submit their profile through a form, and the data is saved in a MySQL database. Saved profiles can be viewed, searched, edited and deleted.

The project follows the MVC pattern:
- Model: `ProfileBean` (JavaBean) and `ProfileDAO` (JDBC database access)
- View: JSP pages
- Controller: Servlets

Data flow: HTML Form -> Servlet (POST) -> ProfileBean -> ProfileDAO (JDBC) -> MySQL -> JSP

## Features
- Create a profile through an HTML form (saved to the database)
- Display the saved profile on a profile card
- View all profiles in a table
- Search profiles by name or Student ID
- Edit an existing profile (Student ID is read-only)
- Delete a profile (with a confirmation prompt)
- Duplicate Student ID detection with an error page
- Responsive, consistent CSS design across all pages

## Technologies Used
- HTML5, CSS3
- Java Servlet and JSP (Java EE 7, javax.servlet)
- JSTL 1.2
- JavaBean
- JDBC with MySQL Connector/J
- MySQL (XAMPP)
- JDK 1.8
- GlassFish Server 4.1.1
- NetBeans IDE 8

## Project Structure
- `src/java/model/ProfileBean.java` - JavaBean (the data model)
- `src/java/dao/ProfileDAO.java` - JDBC database operations
- `src/java/controller/ProfileServlet.java` - saves a new profile
- `src/java/controller/ViewProfilesServlet.java` - lists and searches profiles
- `src/java/controller/EditProfileServlet.java` - shows the edit form and saves changes
- `src/java/controller/DeleteProfileServlet.java` - deletes a profile
- `web/index.html` - profile input form
- `web/profile.jsp` - displays one profile
- `web/viewProfiles.jsp` - lists all profiles
- `web/editProfile.jsp` - edit form
- `web/error.jsp` - error page
- `web/css/style.css` - stylesheet
- `database.sql` - database and table creation script

## How to Run
1. Install JDK 8, NetBeans 8 (with Java EE / GlassFish 4.1.1) and XAMPP.
2. Start **MySQL** in the XAMPP Control Panel.
3. Open phpMyAdmin (`http://localhost/phpmyadmin`), click the **SQL** tab, paste the contents of `database.sql`, and click **Go**. This creates the `StudentProfilesDB` database and the `Profile` table.
4. Clone or download this repository and open the project folder in NetBeans (File > Open Project).
5. Make sure the **MySQL JDBC Driver** library and **JSTL 1.2.1** are listed under the project's Libraries.
6. If your MySQL has a password, set it in `ProfileDAO.java` (the default XAMPP setup uses user `root` with no password).
7. Right-click the project, choose **Clean and Build**, then **Run**.
8. The browser opens the form. Fill it in and click **Submit Profile**.

## Database
- Database: `StudentProfilesDB`
- Table: `Profile` (studentID, name, programme, email, hobbies, introduction)
- Primary key: `studentID`