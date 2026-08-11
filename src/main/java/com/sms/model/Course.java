
package com.sms.model;

public class Course {

    // =========================================================
    // FIELDS
    // =========================================================

    private int courseId;

    private String courseName;

    private String duration;

    private double totalFee;


    // =========================================================
    // DEFAULT CONSTRUCTOR
    // =========================================================

    public Course() {
    }


    // =========================================================
    // PARAMETERIZED CONSTRUCTOR
    // =========================================================

    public Course(
            String courseName,
            String duration,
            double totalFee) {

        this.courseName = courseName;
        this.duration = duration;
        this.totalFee = totalFee;
    }


    // =========================================================
    // GETTERS AND SETTERS
    // =========================================================

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }


    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }


    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }


    public double getTotalFee() {
        return totalFee;
    }

    public void setTotalFee(double totalFee) {
        this.totalFee = totalFee;
    }


    // =========================================================
    // TO STRING
    // =========================================================

    @Override
    public String toString() {

        return "Course{" +
                "courseId=" + courseId +
                ", courseName='" + courseName + '\'' +
                ", duration='" + duration + '\'' +
                ", totalFee=" + totalFee +
                '}';
    }
}

