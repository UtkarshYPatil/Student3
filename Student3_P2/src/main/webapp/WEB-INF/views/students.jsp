<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student Course Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<div class="page">
    <h1>Student Course Management</h1>

    <c:if test="${not empty error}"><p class="error"><c:out value="${error}"/></p></c:if>

    <form class="box" action="students" method="get">
        <label>Course
            <select name="courseId">
                <option value="0">All courses</option>
                <c:forEach var="c" items="${courses}">
                    <option value="${c.id}" ${c.id == selectedCourse ? 'selected' : ''}><c:out value="${c.name}"/></option>
                </c:forEach>
            </select>
        </label>
        <label>Student name contains <input type="text" name="name" value="<c:out value='${param.name}'/>"></label>
        <button type="submit">Filter</button>
    </form>

    <c:choose>
        <c:when test="${empty students}">
            <p>No students found for this filter.</p>
        </c:when>
        <c:otherwise>
            <table>
                <tr><th>Roll No</th><th>Name</th><th>Course</th><th>Status</th></tr>
                <c:forEach var="s" items="${students}">
                    <tr>
                        <td><c:out value="${s.rollNo}"/></td>
                        <td><c:out value="${s.name}"/></td>
                        <td><c:out value="${s.course}"/></td>
                        <td>
                            <c:choose>
                                <c:when test="${s.status == 'Active'}"><span class="success">Active</span></c:when>
                                <c:when test="${s.status == 'Completed'}">Completed</c:when>
                                <c:otherwise><span class="error"><c:out value="${s.status}"/></span></c:otherwise>
                            </c:choose>
                        </td>
                    </tr>
                </c:forEach>
            </table>
            <p>Showing <c:out value="${students.size()}"/> student(s)</p>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>
