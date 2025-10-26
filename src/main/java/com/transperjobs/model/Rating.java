package com.transperjobs.model;

public class Rating {
    private int reportId;
    private int jobId;
    private int reporterId;
    private double promisedCtc;
    private double actualCtc;
    private String reportDescription;
    private int upvotes;
    private String status;

    public Rating() {}

    // Getters and Setters
    public int getReportId() { return reportId; }
    public void setReportId(int reportId) { this.reportId = reportId; }

    public int getJobId() { return jobId; }
    public void setJobId(int jobId) { this.jobId = jobId; }

    public int getReporterId() { return reporterId; }
    public void setReporterId(int reporterId) { this.reporterId = reporterId; }

    public double getPromisedCtc() { return promisedCtc; }
    public void setPromisedCtc(double promisedCtc) { this.promisedCtc = promisedCtc; }

    public double getActualCtc() { return actualCtc; }
    public void setActualCtc(double actualCtc) { this.actualCtc = actualCtc; }

    public String getReportDescription() { return reportDescription; }
    public void setReportDescription(String reportDescription) { this.reportDescription = reportDescription; }

    public int getUpvotes() { return upvotes; }
    public void setUpvotes(int upvotes) { this.upvotes = upvotes; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
