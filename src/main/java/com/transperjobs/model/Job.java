package com.transperjobs.model;

import java.sql.Timestamp;

public class Job {
    private int jobId;
    private int employerId;
    private String jobTitle;
    private double promisedCtc;
    private double actualCtcAvg;
    private String jobDescription;
    private String location;
    private Timestamp postedDate;
    private String companyName;
    private double employerRating;

    public Job() {}

    public Job(int employerId, String jobTitle, double promisedCtc, String jobDescription, String location) {
        this.employerId = employerId;
        this.jobTitle = jobTitle;
        this.promisedCtc = promisedCtc;
        this.jobDescription = jobDescription;
        this.location = location;
    }

    // Getters and Setters
    public int getJobId() { return jobId; }
    public void setJobId(int jobId) { this.jobId = jobId; }

    public int getEmployerId() { return employerId; }
    public void setEmployerId(int employerId) { this.employerId = employerId; }

    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }

    public double getPromisedCtc() { return promisedCtc; }
    public void setPromisedCtc(double promisedCtc) { this.promisedCtc = promisedCtc; }

    public double getActualCtcAvg() { return actualCtcAvg; }
    public void setActualCtcAvg(double actualCtcAvg) { this.actualCtcAvg = actualCtcAvg; }

    public String getJobDescription() { return jobDescription; }
    public void setJobDescription(String jobDescription) { this.jobDescription = jobDescription; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public Timestamp getPostedDate() { return postedDate; }
    public void setPostedDate(Timestamp postedDate) { this.postedDate = postedDate; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public double getEmployerRating() { return employerRating; }
    public void setEmployerRating(double employerRating) { this.employerRating = employerRating; }
}
