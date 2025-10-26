package com.transperjobs.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.transperjobs.dao.JobDAO;

@WebServlet("/apply-job")
public class ApplyJobServlet extends HttpServlet {
    private JobDAO jobDAO = new JobDAO();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }

        int jobId = Integer.parseInt(request.getParameter("jobId"));
        int employeeId = (int) session.getAttribute("userId");

        if (jobDAO.applyForJob(jobId, employeeId)) {
            response.sendRedirect("employee-dashboard?success=applied");
        } else {
            response.sendRedirect("employee-dashboard?error=already-applied");
        }
    }
}
