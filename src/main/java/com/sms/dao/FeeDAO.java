
package com.sms.dao;

import com.sms.model.Fee;
import com.sms.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FeeDAO {

    // =====================================================
    // ADD FEE
    // =====================================================

    public boolean addFee(Fee fee) {

        String sql = """
                INSERT INTO fees
                (student_id, course_id, amount_paid, payment_date, payment_method)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, fee.getStudentId());
            statement.setInt(2, fee.getCourseId());
            statement.setDouble(3, fee.getAmountPaid());

            if (fee.getPaymentDate() != null) {

                statement.setDate(
                        4,
                        java.sql.Date.valueOf(
                                fee.getPaymentDate()
                        )
                );

            } else {

                statement.setDate(4, null);
            }

            statement.setString(
                    5,
                    fee.getPaymentMethod()
            );

            int rowsInserted =
                    statement.executeUpdate();

            return rowsInserted > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error while adding fee."
            );

            e.printStackTrace();

            return false;
        }
    }


    // =====================================================
    // GET ALL FEES
    // =====================================================

    public List<Fee> getAllFees() {

        List<Fee> fees =
                new ArrayList<>();

        String sql = """
                SELECT fee_id,
                       student_id,
                       course_id,
                       amount_paid,
                       payment_date,
                       payment_method
                FROM fees
                ORDER BY fee_id
                """;

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql);

             ResultSet resultSet =
                     statement.executeQuery()) {

            while (resultSet.next()) {

                Fee fee =
                        new Fee();

                fee.setFeeId(
                        resultSet.getInt(
                                "fee_id"
                        )
                );

                fee.setStudentId(
                        resultSet.getInt(
                                "student_id"
                        )
                );

                fee.setCourseId(
                        resultSet.getInt(
                                "course_id"
                        )
                );

                fee.setAmountPaid(
                        resultSet.getDouble(
                                "amount_paid"
                        )
                );

                if (resultSet.getDate(
                        "payment_date"
                ) != null) {

                    fee.setPaymentDate(
                            resultSet
                                    .getDate(
                                            "payment_date"
                                    )
                                    .toLocalDate()
                    );
                }

                fee.setPaymentMethod(
                        resultSet.getString(
                                "payment_method"
                        )
                );

                fees.add(fee);
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error while retrieving fees."
            );

            e.printStackTrace();
        }

        return fees;
    }


    // =====================================================
    // GET FEE BY ID
    // =====================================================

    public Fee getFeeById(int feeId) {

        String sql = """
                SELECT fee_id,
                       student_id,
                       course_id,
                       amount_paid,
                       payment_date,
                       payment_method
                FROM fees
                WHERE fee_id = ?
                """;

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, feeId);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                if (resultSet.next()) {

                    Fee fee =
                            new Fee();

                    fee.setFeeId(
                            resultSet.getInt(
                                    "fee_id"
                            )
                    );

                    fee.setStudentId(
                            resultSet.getInt(
                                    "student_id"
                            )
                    );

                    fee.setCourseId(
                            resultSet.getInt(
                                    "course_id"
                            )
                    );

                    fee.setAmountPaid(
                            resultSet.getDouble(
                                    "amount_paid"
                            )
                    );

                    if (resultSet.getDate(
                            "payment_date"
                    ) != null) {

                        fee.setPaymentDate(
                                resultSet
                                        .getDate(
                                                "payment_date"
                                        )
                                        .toLocalDate()
                        );
                    }

                    fee.setPaymentMethod(
                            resultSet.getString(
                                    "payment_method"
                            )
                    );

                    return fee;
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error while retrieving fee."
            );

            e.printStackTrace();
        }

        return null;
    }


    // =====================================================
    // UPDATE FEE
    // =====================================================

    public boolean updateFee(Fee fee) {

        String sql = """
                UPDATE fees
                SET student_id = ?,
                    course_id = ?,
                    amount_paid = ?,
                    payment_date = ?,
                    payment_method = ?
                WHERE fee_id = ?
                """;

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(
                    1,
                    fee.getStudentId()
            );

            statement.setInt(
                    2,
                    fee.getCourseId()
            );

            statement.setDouble(
                    3,
                    fee.getAmountPaid()
            );

            if (fee.getPaymentDate() != null) {

                statement.setDate(
                        4,
                        java.sql.Date.valueOf(
                                fee.getPaymentDate()
                        )
                );

            } else {

                statement.setDate(
                        4,
                        null
                );
            }

            statement.setString(
                    5,
                    fee.getPaymentMethod()
            );

            statement.setInt(
                    6,
                    fee.getFeeId()
            );

            int rowsUpdated =
                    statement.executeUpdate();

            return rowsUpdated > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error while updating fee."
            );

            e.printStackTrace();

            return false;
        }
    }


    // =====================================================
    // DELETE FEE
    // =====================================================

    public boolean deleteFee(int feeId) {

        String sql = """
                DELETE FROM fees
                WHERE fee_id = ?
                """;

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(
                    1,
                    feeId
            );

            int rowsDeleted =
                    statement.executeUpdate();

            return rowsDeleted > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error while deleting fee."
            );

            e.printStackTrace();

            return false;
        }
    }


    // =====================================================
    // SEARCH FEES
    // =====================================================

    public List<Fee> searchFees(String keyword) {

        List<Fee> fees =
                new ArrayList<>();

        String sql = """
                SELECT fee_id,
                       student_id,
                       course_id,
                       amount_paid,
                       payment_date,
                       payment_method
                FROM fees
                WHERE CAST(fee_id AS CHAR) LIKE ?
                   OR CAST(student_id AS CHAR) LIKE ?
                   OR CAST(course_id AS CHAR) LIKE ?
                   OR payment_method LIKE ?
                ORDER BY fee_id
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

            statement.setString(
                    3,
                    searchPattern
            );

            statement.setString(
                    4,
                    searchPattern
            );

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                while (resultSet.next()) {

                    Fee fee =
                            new Fee();

                    fee.setFeeId(
                            resultSet.getInt(
                                    "fee_id"
                            )
                    );

                    fee.setStudentId(
                            resultSet.getInt(
                                    "student_id"
                            )
                    );

                    fee.setCourseId(
                            resultSet.getInt(
                                    "course_id"
                            )
                    );

                    fee.setAmountPaid(
                            resultSet.getDouble(
                                    "amount_paid"
                            )
                    );

                    if (resultSet.getDate(
                            "payment_date"
                    ) != null) {

                        fee.setPaymentDate(
                                resultSet
                                        .getDate(
                                                "payment_date"
                                        )
                                        .toLocalDate()
                    );
                    }

                    fee.setPaymentMethod(
                            resultSet.getString(
                                    "payment_method"
                            )
                    );

                    fees.add(fee);
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error while searching fees."
            );

            e.printStackTrace();
        }

        return fees;
    }
}

