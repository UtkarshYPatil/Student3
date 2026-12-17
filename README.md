# Student 3 - FSD-II Practical Exam

## Program 1 (E09): Display Student Data Using JSTL Core Tags

Folder: `Student3_P1`

Create a JSP page that displays a collection of student records supplied by a servlet. Use JSTL Core tags: c:forEach to iterate through records, c:if to conditionally display a message, c:choose/c:when/c:otherwise to show a category or alternate message, and c:out to display values. Show a friendly message when the collection is empty. Avoid Java scriptlets in the JSP.

Web app: open the folder in IntelliJ as a Maven project and deploy it to Tomcat 10/11 (e.g. SmartTomcat).

## Program 2 (H09): JSTL-Based Student Course Management Using MVC and MySQL

Folder: `Student3_P2`

Develop a Student Course Management application using Java, JDBC, MySQL, Servlet, JSP and the MVC pattern. Create suitable student/course tables and retrieve records through a DAO. A servlet acts as controller and passes the result collection to a JSP. Use JSTL c:forEach, c:if, c:choose/c:when/c:otherwise and c:out to render the records, show course/status categories and handle empty results. Include a course filter or search option and avoid scriptlets and SQL code in JSP.

Web app: open the folder in IntelliJ as a Maven project and deploy it to Tomcat 10/11 (e.g. SmartTomcat).

Database: MySQL `fsd2` (user `root`, password `root@123`, change in `DBConnection.java`). Create the tables with `src/main/resources/schema.sql` if present, otherwise the program creates them.
