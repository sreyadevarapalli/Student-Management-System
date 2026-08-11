
package com.sms.model;

import java.time.LocalDate;

public class Fee {

    private int feeId;
    private int studentId;
    private int courseId;
    private double amountPaid;
    private LocalDate paymentDate;
    private String paymentMethod;

    // Default constructor
    public Fee() {
    }

    // Constructor without feeId
    public Fee(
            int studentId,
            int courseId,
            double amountPaid,
            LocalDate paymentDate,
            String paymentMethod) {

        this.studentId = studentId;
        this.courseId = courseId;
        this.amountPaid = amountPaid;
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
    }

    // Constructor with feeId
    public Fee(
            int feeId,
            int studentId,
            int courseId,
            double amountPaid,
            LocalDate paymentDate,
            String paymentMethod) {

        this.feeId = feeId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.amountPaid = amountPaid;
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
    }

    public int getFeeId() {
        return feeId;
    }

    public void setFeeId(int feeId) {
        this.feeId = feeId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    @Override
    public String toString() {

        return "Fee{" +
                "feeId=" + feeId +
                ", studentId=" + studentId +
                ", courseId=" + courseId +
                ", amountPaid=" + amountPaid +
                ", paymentDate=" + paymentDate +
                ", paymentMethod='" + paymentMethod + '\'' +
                '}';
    }
}

