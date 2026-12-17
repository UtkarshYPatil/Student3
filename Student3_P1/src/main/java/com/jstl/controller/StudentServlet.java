package com.jstl.controller;

import com.jstl.model.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Student> students = new ArrayList<>();

        // open /students?empty=true to see the "no records" message
        if (!"true".equals(request.getParameter("empty"))) {
            students.add(new Student(101, "Aarav Sharma", "BCA", 88));
            students.add(new Student(102, "Diya Patel", "BSc CS", 72));
            students.add(new Student(103, "Rohan Kulkarni", "BCA", 55));
            students.add(new Student(104, "Sneha Joshi", "MCA", 34));
            students.add(new Student(105, "Kabir <Mehta>", "BTech", 91));
        }

        request.setAttribute("students", students);
        request.getRequestDispatcher("/WEB-INF/views/students.jsp").forward(request, response);
    }
}
