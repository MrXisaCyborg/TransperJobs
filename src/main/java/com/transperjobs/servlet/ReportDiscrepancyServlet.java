package com.transperjobs.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.transperjobs.dao.RatingDAO;
import com.transperjobs.model.Rating;

@WebServlet("/report-discrepancy")
public class ReportDiscrepancyServlet extends HttpServlet {
    private RatingDAO ratingDAO = new RatingDAO();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }

        int jobId = Integer.parseInt(request.getParameter("jobId"));
        int reporterId = (int) session.getAttribute("userId");
        double promisedCtc = Double.parseDouble(request.getParameter("promisedCtc"));
        double actualCtc = Double.parseDouble(request.getParameter("actualCtc"));
        String description = request.getParameter("description");

        Rating rating = new Rating();
        rating.setJobId(jobId);
        rating.setReporterId(reporterId);
        rating.setPromisedCtc(promisedCtc);
        rating.setActualCtc(actualCtc);
        rating.setReportDescription(description);

        if (ratingDAO.reportDiscrepancy(rating)) {
            response.sendRedirect("employee-dashboard?success=reported");
        } else {
            response.sendRedirect("employee-dashboard?error=report-failed");
        }
    }
}
