<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.transperjobs.model.*" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Employee Dashboard - TransperJobs</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<%
    User user = (User) session.getAttribute("user");
    if(user == null) {
        response.sendRedirect("login");
        return;
    }
%>

<div class="navbar">
    <h2>TransperJobs - Employee Portal</h2>
    <div>
        <span>Welcome, <%= user.getUsername() %></span>
        <a href="logout">Logout</a>
    </div>
</div>

<div class="container">
    <h1>Available Jobs</h1>

    <% if(request.getParameter("success") != null) { %>
    <div class="success">Action completed successfully!</div>
    <% } %>

    <div class="jobs-list">
        <%
            List<Job> jobs = (List<Job>) request.getAttribute("jobs");
            if(jobs != null && !jobs.isEmpty()) {
                for(Job job : jobs) {
        %>
        <div class="job-card">
            <h3><%= job.getJobTitle() %></h3>
            <p><strong>Company:</strong> <%= job.getCompanyName() %></p>
            <p><strong>Company Rating:</strong> ⭐ <%= String.format("%.2f", job.getEmployerRating()) %>/5.0</p>
            <p><strong>Promised CTC:</strong> ₹<%= job.getPromisedCtc() %> LPA</p>
            <% if(job.getActualCtcAvg() > 0) { %>
            <p><strong>Reported Avg CTC:</strong> ₹<%= String.format("%.2f", job.getActualCtcAvg()) %> LPA</p>
            <p class="warning">⚠️ Transparency Alert: Reports suggest actual CTC differs</p>
            <% } else { %>
            <p class="info">✓ No discrepancy reports yet</p>
            <% } %>
            <p><strong>Location:</strong> <%= job.getLocation() %></p>
            <p><%= job.getJobDescription() %></p>
            <p><small>Posted: <%= job.getPostedDate() %></small></p>

            <div class="actions">
                <form action="apply-job" method="post" style="display:inline;">
                    <input type="hidden" name="jobId" value="<%= job.getJobId() %>">
                    <button type="submit">Apply Now</button>
                </form>

                <button onclick="showReportForm(<%= job.getJobId() %>, <%= job.getPromisedCtc() %>)">
                    Report Discrepancy
                </button>
            </div>

            <div id="reportForm<%= job.getJobId() %>" class="report-form" style="display:none;">
                <h4>Report CTC Discrepancy</h4>
                <form action="report-discrepancy" method="post">
                    <input type="hidden" name="jobId" value="<%= job.getJobId() %>">
                    <input type="hidden" name="promisedCtc" value="<%= job.getPromisedCtc() %>">

                    <div class="form-group">
                        <label>Actual CTC Received (in LPA):</label>
                        <input type="number" step="0.01" name="actualCtc" required>
                    </div>

                    <div class="form-group">
                        <label>Description:</label>
                        <textarea name="description" rows="3" required></textarea>
                    </div>

                    <button type="submit">Submit Report</button>
                    <button type="button" onclick="hideReportForm(<%= job.getJobId() %>)">Cancel</button>
                </form>
            </div>
        </div>
        <%
            }
        } else {
        %>
        <p>No jobs available.</p>
        <% } %>
    </div>
</div>

<script>
    function showReportForm(jobId, promisedCtc) {
        document.getElementById("reportForm" + jobId).style.display = "block";
    }

    function hideReportForm(jobId) {
        document.getElementById("reportForm" + jobId).style.display = "none";
    }
</script>
</body>
</html>
