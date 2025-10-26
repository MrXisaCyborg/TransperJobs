package com.transperjobs.servlet;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.transperjobs.dao.JobDAO;
import com.transperjobs.model.Job;

@WebServlet("/employer-dashboard")
public class EmployerDashboardServlet extends HttpServlet {
    private JobDAO jobDAO = new JobDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }

        int employerId = (int) session.getAttribute("userId");
        List<Job> jobs = jobDAO.getJobsByEmployer(employerId);

        request.setAttribute("jobs", jobs);
        request.getRequestDispatcher("/WEB-INF/views/employer-dashboard.jsp").forward(request, response);
    }
}
