package com.course.dao;

import com.course.db.DBConnection;
import com.course.model.Course;
import com.course.model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {

    public List<Course> findCourses() throws SQLException {
        List<Course> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM course ORDER BY name");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new Course(rs.getInt("id"), rs.getString("name")));
        }
        return list;
    }

    // courseId 0 means all courses; name is a part of the student name ("" = any)
    public List<Student> findStudents(int courseId, String name) throws SQLException {
        String sql = "SELECT s.roll_no, s.name, c.name AS course, s.status FROM course_student s "
                + "JOIN course c ON s.course_id = c.id "
                + "WHERE (? = 0 OR s.course_id = ?) AND s.name LIKE ? ORDER BY s.roll_no";
        List<Student> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, courseId);
            ps.setInt(2, courseId);
            ps.setString(3, "%" + name + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Student(rs.getString("roll_no"), rs.getString("name"),
                            rs.getString("course"), rs.getString("status")));
                }
            }
        }
        return list;
    }
}
