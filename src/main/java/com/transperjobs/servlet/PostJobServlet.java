package com.transperjobs.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.transperjobs.dao.JobDAO;
import com.transperjobs.model.Job;

@WebServlet("/post-job")
public class PostJobServlet extends HttpServlet {
    private JobDAO jobDAO = new JobDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }

        request.getRequestDispatcher("/WEB-INF/views/post-job.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }

        int employerId = (int) session.getAttribute("userId");
        String jobTitle = request.getParameter("jobTitle");
        double promisedCtc = Double.parseDouble(request.getParameter("promisedCtc"));
        String jobDescription = request.getParameter("jobDescription");
        String location = request.getParameter("location");

        Job job = new Job(employerId, jobTitle, promisedCtc, jobDescription, location);

        if (jobDAO.postJob(job)) {
            response.sendRedirect("employer-dashboard");
        } else {
            request.setAttribute("error", "Failed to post job");
            request.getRequestDispatcher("/WEB-INF/views/post-job.jsp").forward(request, response);
        }
    }
}
