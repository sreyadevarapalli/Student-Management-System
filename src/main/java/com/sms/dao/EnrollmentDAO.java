
package com.sms.dao;

import com.sms.model.Enrollment;
import com.sms.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDAO {

    // =========================================================
    // ADD ENROLLMENT
    // =========================================================

    public boolean addEnrollment(Enrollment enrollment) {

        // First check whether the student is already enrolled
        // in the same course.

        if (isAlreadyEnrolled(
                enrollment.getStudentId(),
                enrollment.getCourseId()
        )) {

            System.out.println(
                    "Student is already enrolled in this course."
            );

            return false;
        }


        String sql = """
                INSERT INTO enrollments
                (student_id, course_id, enrollment_date, status)
                VALUES (?, ?, ?, ?)
                """;


        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(
                    1,
                    enrollment.getStudentId()
            );


            statement.setInt(
                    2,
                    enrollment.getCourseId()
            );


            if (
                    enrollment.getEnrollmentDate()
                            != null
            ) {

                statement.setDate(
                        3,
                        java.sql.Date.valueOf(
                                enrollment.getEnrollmentDate()
                        )
                );

            } else {

                statement.setDate(
                        3,
                        null
                );
            }


            statement.setString(
                    4,
                    enrollment.getStatus()
            );


            int rowsInserted =
                    statement.executeUpdate();


            return rowsInserted > 0;


        } catch (SQLException e) {

            System.out.println(
                    "Error while adding enrollment."
            );

            e.printStackTrace();

            return false;
        }
    }


    // =========================================================
    // GET ALL ENROLLMENTS
    // =========================================================

    public List<Enrollment> getAllEnrollments() {

        List<Enrollment> enrollments =
                new ArrayList<>();


        String sql = """
                SELECT enrollment_id,
                       student_id,
                       course_id,
                       enrollment_date,
                       status
                FROM enrollments
                ORDER BY enrollment_id
                """;


        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql);

                ResultSet resultSet =
                        statement.executeQuery()
        ) {

            while (resultSet.next()) {

                Enrollment enrollment =
                        new Enrollment();


                enrollment.setEnrollmentId(
                        resultSet.getInt(
                                "enrollment_id"
                        )
                );


                enrollment.setStudentId(
                        resultSet.getInt(
                                "student_id"
                        )
                );


                enrollment.setCourseId(
                        resultSet.getInt(
                                "course_id"
                        )
                );


                if (
                        resultSet.getDate(
                                "enrollment_date"
                        ) != null
                ) {

                    enrollment.setEnrollmentDate(
                            resultSet
                                    .getDate(
                                            "enrollment_date"
                                    )
                                    .toLocalDate()
                    );
                }


                enrollment.setStatus(
                        resultSet.getString(
                                "status"
                        )
                );


                enrollments.add(
                        enrollment
                );
            }


        } catch (SQLException e) {

            System.out.println(
                    "Error while retrieving enrollments."
            );

            e.printStackTrace();
        }


        return enrollments;
    }


    // =========================================================
    // GET ENROLLMENT BY ID
    // =========================================================

    public Enrollment getEnrollmentById(
            int enrollmentId
    ) {

        String sql = """
                SELECT enrollment_id,
                       student_id,
                       course_id,
                       enrollment_date,
                       status
                FROM enrollments
                WHERE enrollment_id = ?
                """;


        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(
                    1,
                    enrollmentId
            );


            try (
                    ResultSet resultSet =
                            statement.executeQuery()
            ) {

                if (resultSet.next()) {

                    Enrollment enrollment =
                            new Enrollment();


                    enrollment.setEnrollmentId(
                            resultSet.getInt(
                                    "enrollment_id"
                            )
                    );


                    enrollment.setStudentId(
                            resultSet.getInt(
                                    "student_id"
                            )
                    );


                    enrollment.setCourseId(
                            resultSet.getInt(
                                    "course_id"
                            )
                    );


                    if (
                            resultSet.getDate(
                                    "enrollment_date"
                            ) != null
                    ) {

                        enrollment.setEnrollmentDate(
                                resultSet
                                        .getDate(
                                                "enrollment_date"
                                        )
                                        .toLocalDate()
                        );
                    }


                    enrollment.setStatus(
                            resultSet.getString(
                                    "status"
                            )
                    );


                    return enrollment;
                }
            }


        } catch (SQLException e) {

            System.out.println(
                    "Error while retrieving enrollment."
            );

            e.printStackTrace();
        }


        return null;
    }


    // =========================================================
    // UPDATE ENROLLMENT
    // =========================================================

    public boolean updateEnrollment(
            Enrollment enrollment
    ) {

        String sql = """
                UPDATE enrollments
                SET student_id = ?,
                    course_id = ?,
                    enrollment_date = ?,
                    status = ?
                WHERE enrollment_id = ?
                """;


        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(
                    1,
                    enrollment.getStudentId()
            );


            statement.setInt(
                    2,
                    enrollment.getCourseId()
            );


            if (
                    enrollment.getEnrollmentDate()
                            != null
            ) {

                statement.setDate(
                        3,
                        java.sql.Date.valueOf(
                                enrollment.getEnrollmentDate()
                        )
                );

            } else {

                statement.setDate(
                        3,
                        null
                );
            }


            statement.setString(
                    4,
                    enrollment.getStatus()
            );


            statement.setInt(
                    5,
                    enrollment.getEnrollmentId()
            );


            int rowsUpdated =
                    statement.executeUpdate();


            return rowsUpdated > 0;


        } catch (SQLException e) {

            System.out.println(
                    "Error while updating enrollment."
            );

            e.printStackTrace();

            return false;
        }
    }


    // =========================================================
    // DELETE ENROLLMENT
    // =========================================================

    public boolean deleteEnrollment(
            int enrollmentId
    ) {

        String sql = """
                DELETE FROM enrollments
                WHERE enrollment_id = ?
                """;


        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(
                    1,
                    enrollmentId
            );


            int rowsDeleted =
                    statement.executeUpdate();


            return rowsDeleted > 0;


        } catch (SQLException e) {

            System.out.println(
                    "Error while deleting enrollment."
            );

            e.printStackTrace();

            return false;
        }
    }


    // =========================================================
    // SEARCH ENROLLMENTS
    // =========================================================

    public List<Enrollment> searchEnrollments(
            String keyword
    ) {

        List<Enrollment> enrollments =
                new ArrayList<>();


        String sql = """
                SELECT enrollment_id,
                       student_id,
                       course_id,
                       enrollment_date,
                       status
                FROM enrollments
                WHERE CAST(enrollment_id AS CHAR)
                        LIKE ?
                   OR CAST(student_id AS CHAR)
                        LIKE ?
                   OR CAST(course_id AS CHAR)
                        LIKE ?
                   OR status LIKE ?
                ORDER BY enrollment_id
                """;


        String searchPattern =
                "%" + keyword + "%";


        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(
                    1,
                    searchPattern
            );


            statement.setString(
                    2,
                    searchPattern
            );


            statement.setString(
                    3,
                    searchPattern
            );


            statement.setString(
                    4,
                    searchPattern
            );


            try (
                    ResultSet resultSet =
                            statement.executeQuery()
            ) {

                while (resultSet.next()) {

                    Enrollment enrollment =
                            new Enrollment();


                    enrollment.setEnrollmentId(
                            resultSet.getInt(
                                    "enrollment_id"
                            )
                    );


                    enrollment.setStudentId(
                            resultSet.getInt(
                                    "student_id"
                            )
                    );


                    enrollment.setCourseId(
                            resultSet.getInt(
                                    "course_id"
                            )
                    );


                    if (
                            resultSet.getDate(
                                    "enrollment_date"
                            ) != null
                    ) {

                        enrollment.setEnrollmentDate(
                                resultSet
                                        .getDate(
                                                "enrollment_date"
                                        )
                                        .toLocalDate()
                        );
                    }


                    enrollment.setStatus(
                            resultSet.getString(
                                    "status"
                            )
                    );


                    enrollments.add(
                            enrollment
                    );
                }
            }


        } catch (SQLException e) {

            System.out.println(
                    "Error while searching enrollments."
            );

            e.printStackTrace();
        }


        return enrollments;
    }


    // =========================================================
    // CHECK DUPLICATE ENROLLMENT
    // =========================================================

    public boolean isAlreadyEnrolled(
            int studentId,
            int courseId
    ) {

        String sql = """
                SELECT COUNT(*)
                FROM enrollments
                WHERE student_id = ?
                  AND course_id = ?
                """;


        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(
                    1,
                    studentId
            );


            statement.setInt(
                    2,
                    courseId
            );


            try (
                    ResultSet resultSet =
                            statement.executeQuery()
            ) {

                if (resultSet.next()) {

                    return resultSet.getInt(
                            1
                    ) > 0;
                }
            }


        } catch (SQLException e) {

            System.out.println(
                    "Error while checking enrollment."
            );

            e.printStackTrace();
        }


        return false;
    }
}

