package com.sms.dao;

import com.sms.model.Report;
import com.sms.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReportDAO {

    public Report getSummaryReport() {

        int totalStudents = 0;
        int totalCourses = 0;
        int totalEnrollments = 0;
        double totalFeesCollected = 0.0;

        String studentSql = "SELECT COUNT(*) FROM students";
        String courseSql = "SELECT COUNT(*) FROM courses";
        String enrollmentSql = "SELECT COUNT(*) FROM enrollments";
        String feeSql = "SELECT COALESCE(SUM(amount_paid), 0) FROM fees";

        try (Connection connection = DBConnection.getConnection()) {

            try (PreparedStatement statement = connection.prepareStatement(studentSql);
                 ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) totalStudents = resultSet.getInt(1);
            }

            try (PreparedStatement statement = connection.prepareStatement(courseSql);
                 ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) totalCourses = resultSet.getInt(1);
            }

            try (PreparedStatement statement = connection.prepareStatement(enrollmentSql);
                 ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) totalEnrollments = resultSet.getInt(1);
            }

            try (PreparedStatement statement = connection.prepareStatement(feeSql);
                 ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) totalFeesCollected = resultSet.getDouble(1);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to generate summary report.", e);
        }

        return new Report(
                "Summary",
                "Student Management System Summary",
                totalStudents,
                totalCourses,
                totalEnrollments,
                totalFeesCollected
        );
    }

    public List<Object[]> getStudentReport() {

        List<Object[]> rows = new ArrayList<>();

        String sql = """
                SELECT student_id,
                       name,
                       email,
                       phone,
                       gender,
                       date_of_birth,
                       address,
                       admission_date
                FROM students
                ORDER BY student_id
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                rows.add(new Object[]{
                        resultSet.getInt("student_id"),
                        resultSet.getString("name"),
                        resultSet.getString("email"),
                        resultSet.getString("phone"),
                        resultSet.getString("gender"),
                        resultSet.getDate("date_of_birth"),
                        resultSet.getString("address"),
                        resultSet.getDate("admission_date")
                });
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to generate student report.", e);
        }

        return rows;
    }

    public List<Object[]> getCourseReport() {

        List<Object[]> rows = new ArrayList<>();

        String sql = """
                SELECT course_id,
                       course_name,
                       duration,
                       total_fee
                FROM courses
                ORDER BY course_id
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                rows.add(new Object[]{
                        resultSet.getInt("course_id"),
                        resultSet.getString("course_name"),
                        resultSet.getString("duration"),
                        resultSet.getDouble("total_fee")
                });
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to generate course report.", e);
        }

        return rows;
    }

    public List<Object[]> getEnrollmentReport() {

        List<Object[]> rows = new ArrayList<>();

        String sql = """
                SELECT e.enrollment_id,
                       e.student_id,
                       s.name AS student_name,
                       e.course_id,
                       c.course_name,
                       e.enrollment_date,
                       e.status
                FROM enrollments e
                JOIN students s ON e.student_id = s.student_id
                JOIN courses c ON e.course_id = c.course_id
                ORDER BY e.enrollment_id
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                rows.add(new Object[]{
                        resultSet.getInt("enrollment_id"),
                        resultSet.getInt("student_id"),
                        resultSet.getString("student_name"),
                        resultSet.getInt("course_id"),
                        resultSet.getString("course_name"),
                        resultSet.getDate("enrollment_date"),
                        resultSet.getString("status")
                });
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to generate enrollment report.", e);
        }

        return rows;
    }

    public List<Object[]> getFeeReport() {

        List<Object[]> rows = new ArrayList<>();

        String sql = """
                SELECT f.fee_id,
                       f.student_id,
                       s.name AS student_name,
                       f.course_id,
                       c.course_name,
                       f.amount_paid,
                       f.payment_date,
                       f.payment_method
                FROM fees f
                JOIN students s ON f.student_id = s.student_id
                JOIN courses c ON f.course_id = c.course_id
                ORDER BY f.fee_id
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                rows.add(new Object[]{
                        resultSet.getInt("fee_id"),
                        resultSet.getInt("student_id"),
                        resultSet.getString("student_name"),
                        resultSet.getInt("course_id"),
                        resultSet.getString("course_name"),
                        resultSet.getDouble("amount_paid"),
                        resultSet.getDate("payment_date"),
                        resultSet.getString("payment_method")
                });
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to generate fee report.", e);
        }

        return rows;
    }
}
