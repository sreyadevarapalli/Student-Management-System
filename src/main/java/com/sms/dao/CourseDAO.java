
package com.sms.dao;

import com.sms.model.Course;
import com.sms.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {

    // =========================================================
    // CREATE - Add Course
    // =========================================================

    public boolean addCourse(Course course) {

        String sql = """
                INSERT INTO courses
                (course_name, duration, total_fee)
                VALUES (?, ?, ?)
                """;

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(
                    1,
                    course.getCourseName()
            );

            statement.setString(
                    2,
                    course.getDuration()
            );

            statement.setDouble(
                    3,
                    course.getTotalFee()
            );

            int rowsInserted =
                    statement.executeUpdate();

            return rowsInserted > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error while adding course."
            );

            e.printStackTrace();

            return false;
        }
    }


    // =========================================================
    // READ - Get All Courses
    // =========================================================

    public List<Course> getAllCourses() {

        List<Course> courses =
                new ArrayList<>();

        String sql = """
                SELECT course_id,
                       course_name,
                       duration,
                       total_fee
                FROM courses
                ORDER BY course_id
                """;

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql);

             ResultSet resultSet =
                     statement.executeQuery()) {

            while (resultSet.next()) {

                Course course =
                        mapResultSetToCourse(
                                resultSet
                        );

                courses.add(course);
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error while retrieving courses."
            );

            e.printStackTrace();
        }

        return courses;
    }


    // =========================================================
    // READ - Get Course By ID
    // =========================================================

    public Course getCourseById(
            int courseId) {

        String sql = """
                SELECT course_id,
                       course_name,
                       duration,
                       total_fee
                FROM courses
                WHERE course_id = ?
                """;

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(
                    1,
                    courseId
            );

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                if (resultSet.next()) {

                    return mapResultSetToCourse(
                            resultSet
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error while retrieving course."
            );

            e.printStackTrace();
        }

        return null;
    }


    // =========================================================
    // UPDATE - Update Course
    // =========================================================

    public boolean updateCourse(
            Course course) {

        String sql = """
                UPDATE courses
                SET course_name = ?,
                    duration = ?,
                    total_fee = ?
                WHERE course_id = ?
                """;

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(
                    1,
                    course.getCourseName()
            );

            statement.setString(
                    2,
                    course.getDuration()
            );

            statement.setDouble(
                    3,
                    course.getTotalFee()
            );

            statement.setInt(
                    4,
                    course.getCourseId()
            );

            int rowsUpdated =
                    statement.executeUpdate();

            return rowsUpdated > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error while updating course."
            );

            e.printStackTrace();

            return false;
        }
    }


    // =========================================================
    // DELETE - Delete Course
    // =========================================================

    public boolean deleteCourse(
            int courseId) {

        String sql = """
                DELETE FROM courses
                WHERE course_id = ?
                """;

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(
                    1,
                    courseId
            );

            int rowsDeleted =
                    statement.executeUpdate();

            return rowsDeleted > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error while deleting course."
            );

            e.printStackTrace();

            return false;
        }
    }


    // =========================================================
    // SEARCH - Search Courses
    // =========================================================

    public List<Course> searchCourses(
            String keyword) {

        List<Course> courses =
                new ArrayList<>();

        String sql = """
                SELECT course_id,
                       course_name,
                       duration,
                       total_fee
                FROM courses
                WHERE course_name LIKE ?
                   OR duration LIKE ?
                ORDER BY course_id
                """;

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            String searchPattern =
                    "%" + keyword + "%";

            statement.setString(
                    1,
                    searchPattern
            );

            statement.setString(
                    2,
                    searchPattern
            );

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                while (resultSet.next()) {

                    Course course =
                            mapResultSetToCourse(
                                    resultSet
                            );

                    courses.add(course);
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error while searching courses."
            );

            e.printStackTrace();
        }

        return courses;
    }


    // =========================================================
    // HELPER METHOD
    // Convert ResultSet → Course
    // =========================================================

    private Course mapResultSetToCourse(
            ResultSet resultSet)
            throws SQLException {

        Course course =
                new Course();

        course.setCourseId(
                resultSet.getInt(
                        "course_id"
                )
        );

        course.setCourseName(
                resultSet.getString(
                        "course_name"
                )
        );

        course.setDuration(
                resultSet.getString(
                        "duration"
                )
        );

        course.setTotalFee(
                resultSet.getDouble(
                        "total_fee"
                )
        );

        return course;
    }
}

