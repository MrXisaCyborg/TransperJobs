package com.transperjobs.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.transperjobs.model.Job;
import com.transperjobs.utils.DBConnection;

public class JobDAO {

    public boolean postJob(Job job) {
        String sql = "INSERT INTO jobs (employer_id, job_title, promised_ctc, job_description, location) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, job.getEmployerId());
            stmt.setString(2, job.getJobTitle());
            stmt.setDouble(3, job.getPromisedCtc());
            stmt.setString(4, job.getJobDescription());
            stmt.setString(5, job.getLocation());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Job> getAllJobs() {
        List<Job> jobs = new ArrayList<>();
        String sql = "SELECT j.*, u.company_name, u.transparency_score FROM jobs j " +
                "JOIN users u ON j.employer_id = u.user_id ORDER BY j.posted_date DESC";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Job job = new Job();
                job.setJobId(rs.getInt("job_id"));
                job.setEmployerId(rs.getInt("employer_id"));
                job.setJobTitle(rs.getString("job_title"));
                job.setPromisedCtc(rs.getDouble("promised_ctc"));
                job.setActualCtcAvg(rs.getDouble("actual_ctc_avg"));
                job.setJobDescription(rs.getString("job_description"));
                job.setLocation(rs.getString("location"));
                job.setPostedDate(rs.getTimestamp("posted_date"));
                job.setCompanyName(rs.getString("company_name"));
                job.setEmployerRating(rs.getDouble("transparency_score"));
                jobs.add(job);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return jobs;
    }

    public List<Job> getJobsByEmployer(int employerId) {
        List<Job> jobs = new ArrayList<>();
        String sql = "SELECT * FROM jobs WHERE employer_id = ? ORDER BY posted_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, employerId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Job job = new Job();
                job.setJobId(rs.getInt("job_id"));
                job.setEmployerId(rs.getInt("employer_id"));
                job.setJobTitle(rs.getString("job_title"));
                job.setPromisedCtc(rs.getDouble("promised_ctc"));
                job.setActualCtcAvg(rs.getDouble("actual_ctc_avg"));
                job.setJobDescription(rs.getString("job_description"));
                job.setLocation(rs.getString("location"));
                job.setPostedDate(rs.getTimestamp("posted_date"));
                jobs.add(job);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return jobs;
    }

    public Job getJobById(int jobId) {
        String sql = "SELECT j.*, u.company_name, u.transparency_score FROM jobs j " +
                "JOIN users u ON j.employer_id = u.user_id WHERE j.job_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, jobId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Job job = new Job();
                job.setJobId(rs.getInt("job_id"));
                job.setEmployerId(rs.getInt("employer_id"));
                job.setJobTitle(rs.getString("job_title"));
                job.setPromisedCtc(rs.getDouble("promised_ctc"));
                job.setActualCtcAvg(rs.getDouble("actual_ctc_avg"));
                job.setJobDescription(rs.getString("job_description"));
                job.setLocation(rs.getString("location"));
                job.setPostedDate(rs.getTimestamp("posted_date"));
                job.setCompanyName(rs.getString("company_name"));
                job.setEmployerRating(rs.getDouble("transparency_score"));
                return job;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean applyForJob(int jobId, int employeeId) {
        String sql = "INSERT INTO applications (job_id, employee_id) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, jobId);
            stmt.setInt(2, employeeId);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
