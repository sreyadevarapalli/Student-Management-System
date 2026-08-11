package com.sms.model;

public class Report {

    private String reportType;
    private String description;
    private int totalStudents;
    private int totalCourses;
    private int totalEnrollments;
    private double totalFeesCollected;

    public Report() {
    }

    public Report(
            String reportType,
            String description,
            int totalStudents,
            int totalCourses,
            int totalEnrollments,
            double totalFeesCollected
    ) {
        this.reportType = reportType;
        this.description = description;
        this.totalStudents = totalStudents;
        this.totalCourses = totalCourses;
        this.totalEnrollments = totalEnrollments;
        this.totalFeesCollected = totalFeesCollected;
    }

    public String getReportType() {
        return reportType;
    }

    public void setReportType(String reportType) {
        this.reportType = reportType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getTotalStudents() {
        return totalStudents;
    }

    public void setTotalStudents(int totalStudents) {
        this.totalStudents = totalStudents;
    }

    public int getTotalCourses() {
        return totalCourses;
    }

    public void setTotalCourses(int totalCourses) {
        this.totalCourses = totalCourses;
    }

    public int getTotalEnrollments() {
        return totalEnrollments;
    }

    public void setTotalEnrollments(int totalEnrollments) {
        this.totalEnrollments = totalEnrollments;
    }

    public double getTotalFeesCollected() {
        return totalFeesCollected;
    }

    public void setTotalFeesCollected(double totalFeesCollected) {
        this.totalFeesCollected = totalFeesCollected;
    }

    @Override
    public String toString() {
        return "Report{" +
                "reportType='" + reportType + '\'' +
                ", description='" + description + '\'' +
                ", totalStudents=" + totalStudents +
                ", totalCourses=" + totalCourses +
                ", totalEnrollments=" + totalEnrollments +
                ", totalFeesCollected=" + totalFeesCollected +
                '}';
    }
}
