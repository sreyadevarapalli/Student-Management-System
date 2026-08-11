
package com.sms.dao;

import com.sms.model.Student;
import com.sms.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // =========================================================
    // CREATE - Add Student
    // =========================================================

    public boolean addStudent(Student student) {

        String sql = """
                INSERT INTO students
                (name, email, phone, gender, date_of_birth, address)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, student.getName());
            statement.setString(2, student.getEmail());
            statement.setString(3, student.getPhone());
            statement.setString(4, student.getGender());

            if (student.getDateOfBirth() != null) {

                statement.setDate(
                        5,
                        java.sql.Date.valueOf(
                                student.getDateOfBirth()
                        )
                );

            } else {

                statement.setDate(5, null);
            }

            statement.setString(6, student.getAddress());

            int rowsInserted = statement.executeUpdate();

            return rowsInserted > 0;

        } catch (SQLException e) {

            System.out.println("Error while adding student.");
            e.printStackTrace();

            return false;
        }
    }


    // =========================================================
    // READ - Get All Students
    // =========================================================

    public List<Student> getAllStudents() {

        List<Student> students = new ArrayList<>();

        String sql = """
                SELECT student_id,
                       name,
                       email,
                       phone,
                       gender,
                       date_of_birth,
                       address
                FROM students
                ORDER BY student_id
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet resultSet =
                     statement.executeQuery()) {

            while (resultSet.next()) {

                Student student = mapResultSetToStudent(resultSet);

                students.add(student);
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error while retrieving students."
            );

            e.printStackTrace();
        }

        return students;
    }


    // =========================================================
    // READ - Get Student By ID
    // =========================================================

    public Student getStudentById(int studentId) {

        String sql = """
                SELECT student_id,
                       name,
                       email,
                       phone,
                       gender,
                       date_of_birth,
                       address
                FROM students
                WHERE student_id = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, studentId);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                if (resultSet.next()) {

                    return mapResultSetToStudent(resultSet);
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error while retrieving student."
            );

            e.printStackTrace();
        }

        return null;
    }


    // =========================================================
    // UPDATE - Update Student
    // =========================================================

    public boolean updateStudent(Student student) {

        String sql = """
                UPDATE students
                SET name = ?,
                    email = ?,
                    phone = ?,
                    gender = ?,
                    date_of_birth = ?,
                    address = ?
                WHERE student_id = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, student.getName());
            statement.setString(2, student.getEmail());
            statement.setString(3, student.getPhone());
            statement.setString(4, student.getGender());

            if (student.getDateOfBirth() != null) {

                statement.setDate(
                        5,
                        java.sql.Date.valueOf(
                                student.getDateOfBirth()
                        )
                );

            } else {

                statement.setDate(5, null);
            }

            statement.setString(6, student.getAddress());

            statement.setInt(
                    7,
                    student.getStudentId()
            );

            int rowsUpdated = statement.executeUpdate();

            return rowsUpdated > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error while updating student."
            );

            e.printStackTrace();

            return false;
        }
    }


    // =========================================================
    // DELETE - Delete Student
    // =========================================================

    public boolean deleteStudent(int studentId) {

        String sql = """
                DELETE FROM students
                WHERE student_id = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, studentId);

            int rowsDeleted = statement.executeUpdate();

            return rowsDeleted > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error while deleting student."
            );

            e.printStackTrace();

            return false;
        }
    }


    // =========================================================
    // SEARCH - Search Students
    // =========================================================

    public List<Student> searchStudents(String keyword) {

        List<Student> students = new ArrayList<>();

        String sql = """
                SELECT student_id,
                       name,
                       email,
                       phone,
                       gender,
                       date_of_birth,
                       address
                FROM students
                WHERE name LIKE ?
                   OR email LIKE ?
                   OR phone LIKE ?
                ORDER BY student_id
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            String searchPattern = "%" + keyword + "%";

            statement.setString(1, searchPattern);
            statement.setString(2, searchPattern);
            statement.setString(3, searchPattern);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                while (resultSet.next()) {

                    Student student =
                            mapResultSetToStudent(resultSet);

                    students.add(student);
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error while searching students."
            );

            e.printStackTrace();
        }

        return students;
    }


    // =========================================================
    // HELPER METHOD - Convert ResultSet to Student
    // =========================================================

    private Student mapResultSetToStudent(
            ResultSet resultSet) throws SQLException {

        Student student = new Student();

        student.setStudentId(
                resultSet.getInt("student_id")
        );

        student.setName(
                resultSet.getString("name")
        );

        student.setEmail(
                resultSet.getString("email")
        );

        student.setPhone(
                resultSet.getString("phone")
        );

        student.setGender(
                resultSet.getString("gender")
        );

        if (resultSet.getDate("date_of_birth") != null) {

            student.setDateOfBirth(
                    resultSet
                            .getDate("date_of_birth")
                            .toLocalDate()
            );
        }

        student.setAddress(
                resultSet.getString("address")
        );

        return student;
    }
}

