package com.transperjobs.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.transperjobs.model.Rating;
import com.transperjobs.utils.DBConnection;

public class RatingDAO {

    public boolean reportDiscrepancy(Rating rating) {
        String sql = "INSERT INTO discrepancy_reports (job_id, reporter_id, promised_ctc, actual_ctc, report_description) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, rating.getJobId());
            stmt.setInt(2, rating.getReporterId());
            stmt.setDouble(3, rating.getPromisedCtc());
            stmt.setDouble(4, rating.getActualCtc());
            stmt.setString(5, rating.getReportDescription());

            int result = stmt.executeUpdate();

            if (result > 0) {
                updateEmployerRating(rating.getJobId());
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private void updateEmployerRating(int jobId) {
        String sql = "SELECT j.employer_id, AVG(dr.actual_ctc) as avg_actual FROM jobs j " +
                "JOIN discrepancy_reports dr ON j.job_id = dr.job_id " +
                "WHERE dr.status = 'verified' AND j.job_id = ? GROUP BY j.employer_id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, jobId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                int employerId = rs.getInt("employer_id");
                double avgActual = rs.getDouble("avg_actual");

                String updateSql = "UPDATE jobs SET actual_ctc_avg = ? WHERE job_id = ?";
                PreparedStatement updateStmt = conn.prepareStatement(updateSql);
                updateStmt.setDouble(1, avgActual);
                updateStmt.setInt(2, jobId);
                updateStmt.executeUpdate();

                calculateTransparencyScore(employerId);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void calculateTransparencyScore(int employerId) {
        String sql = "SELECT AVG(CASE WHEN actual_ctc_avg IS NULL THEN 5.0 " +
                "ELSE (actual_ctc_avg / promised_ctc) * 5.0 END) as score " +
                "FROM jobs WHERE employer_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, employerId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                double score = rs.getDouble("score");
                String updateSql = "UPDATE users SET transparency_score = ? WHERE user_id = ?";
                PreparedStatement updateStmt = conn.prepareStatement(updateSql);
                updateStmt.setDouble(1, score);
                updateStmt.setInt(2, employerId);
                updateStmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Rating> getReportsByJob(int jobId) {
        List<Rating> reports = new ArrayList<>();
        String sql = "SELECT * FROM discrepancy_reports WHERE job_id = ? ORDER BY reported_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, jobId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Rating rating = new Rating();
                rating.setReportId(rs.getInt("report_id"));
                rating.setJobId(rs.getInt("job_id"));
                rating.setReporterId(rs.getInt("reporter_id"));
                rating.setPromisedCtc(rs.getDouble("promised_ctc"));
                rating.setActualCtc(rs.getDouble("actual_ctc"));
                rating.setReportDescription(rs.getString("report_description"));
                rating.setUpvotes(rs.getInt("upvotes"));
                rating.setStatus(rs.getString("status"));
                reports.add(rating);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return reports;
    }
}
