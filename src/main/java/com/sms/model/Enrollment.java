
package com.sms.model;

import java.time.LocalDate;

public class Enrollment {

    private int enrollmentId;

    private int studentId;

    private int courseId;

    private LocalDate enrollmentDate;

    private String status;


    // =========================================================
    // DEFAULT CONSTRUCTOR
    // =========================================================

    public Enrollment() {
    }


    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public Enrollment(
            int studentId,
            int courseId,
            LocalDate enrollmentDate,
            String status
    ) {

        this.studentId = studentId;

        this.courseId = courseId;

        this.enrollmentDate = enrollmentDate;

        this.status = status;
    }


    // =========================================================
    // GETTERS AND SETTERS
    // =========================================================

    public int getEnrollmentId() {

        return enrollmentId;
    }


    public void setEnrollmentId(
            int enrollmentId
    ) {

        this.enrollmentId = enrollmentId;
    }


    public int getStudentId() {

        return studentId;
    }


    public void setStudentId(
            int studentId
    ) {

        this.studentId = studentId;
    }


    public int getCourseId() {

        return courseId;
    }


    public void setCourseId(
            int courseId
    ) {

        this.courseId = courseId;
    }


    public LocalDate getEnrollmentDate() {

        return enrollmentDate;
    }


    public void setEnrollmentDate(
            LocalDate enrollmentDate
    ) {

        this.enrollmentDate = enrollmentDate;
    }


    public String getStatus() {

        return status;
    }


    public void setStatus(
            String status
    ) {

        this.status = status;
    }


    // =========================================================
    // TO STRING
    // =========================================================

    @Override
    public String toString() {

        return "Enrollment{" +

                "enrollmentId=" +
                enrollmentId +

                ", studentId=" +
                studentId +

                ", courseId=" +
                courseId +

                ", enrollmentDate=" +
                enrollmentDate +

                ", status='" +
                status +
                '\'' +

                '}';
    }
}

