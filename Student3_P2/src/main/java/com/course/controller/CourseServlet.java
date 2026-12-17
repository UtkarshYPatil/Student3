package com.course.controller;

import com.course.dao.CourseDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

// Controller: reads the filter, asks the DAO (Model) for data, forwards to the JSP (View)
@WebServlet("/students")
public class CourseServlet extends HttpServlet {
    private final CourseDAO dao = new CourseDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int courseId = 0;
        String course = request.getParameter("courseId");
        if (course != null && course.matches("\\d+")) courseId = Integer.parseInt(course);

        String name = request.getParameter("name");
        if (name == null) name = "";

        try {
            request.setAttribute("courses", dao.findCourses());
            request.setAttribute("students", dao.findStudents(courseId, name.trim()));
        } catch (SQLException e) {
            request.setAttribute("error", "Database error: " + e.getMessage());
        }
        request.setAttribute("selectedCourse", courseId);
        request.getRequestDispatcher("/WEB-INF/views/students.jsp").forward(request, response);
    }
}
