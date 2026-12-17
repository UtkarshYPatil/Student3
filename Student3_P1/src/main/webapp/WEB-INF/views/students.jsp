<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student List</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<div class="page">
    <h1>Student Records</h1>

    <c:if test="${empty students}">
        <p class="error">No student records are available right now.</p>
    </c:if>

    <c:if test="${not empty students}">
        <table>
            <tr><th>Roll No</th><th>Name</th><th>Course</th><th>Marks</th><th>Category</th></tr>
            <c:forEach var="s" items="${students}">
                <tr>
                    <td><c:out value="${s.rollNo}"/></td>
                    <%-- c:out escapes < and >, so a name like Kabir <Mehta> is shown safely --%>
                    <td><c:out value="${s.name}"/></td>
                    <td><c:out value="${s.course}"/></td>
                    <td><c:out value="${s.marks}"/></td>
                    <td>
                        <c:choose>
                            <c:when test="${s.marks >= 75}">Distinction</c:when>
                            <c:when test="${s.marks >= 40}">Pass</c:when>
                            <c:otherwise>Fail</c:otherwise>
                        </c:choose>
                    </td>
                </tr>
            </c:forEach>
        </table>
        <p>Total students: <c:out value="${students.size()}"/></p>
    </c:if>

    <a href="${pageContext.request.contextPath}/students">All students</a> |
    <a href="${pageContext.request.contextPath}/students?empty=true">Empty list</a>
</div>
</body>
</html>
