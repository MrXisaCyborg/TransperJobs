<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.transperjobs.model.*" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Employer Dashboard - TransperJobs</title>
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
    <h2>TransperJobs - Employer Portal</h2>
    <div>
        <span>Welcome, <%= user.getUsername() %> | Rating: <%= String.format("%.2f", user.getTransparencyScore()) %>/5.0</span>
        <a href="logout">Logout</a>
    </div>
</div>

<div class="container">
    <h1>Your Posted Jobs</h1>
    <a href="post-job" class="btn">Post New Job</a>

    <div class="jobs-list">
        <%
            List<Job> jobs = (List<Job>) request.getAttribute("jobs");
            if(jobs != null && !jobs.isEmpty()) {
                for(Job job : jobs) {
        %>
        <div class="job-card">
            <h3><%= job.getJobTitle() %></h3>
            <p><strong>Promised CTC:</strong> ₹<%= job.getPromisedCtc() %> LPA</p>
            <% if(job.getActualCtcAvg() > 0) { %>
            <p><strong>Reported Avg CTC:</strong> ₹<%= String.format("%.2f", job.getActualCtcAvg()) %> LPA</p>
            <p class="warning">Discrepancy: ₹<%= String.format("%.2f", (job.getPromisedCtc() - job.getActualCtcAvg())) %> LPA</p>
            <% } %>
            <p><strong>Location:</strong> <%= job.getLocation() %></p>
            <p><%= job.getJobDescription() %></p>
            <p><small>Posted: <%= job.getPostedDate() %></small></p>
        </div>
        <%
            }
        } else {
        %>
        <p>No jobs posted yet.</p>
        <% } %>
    </div>
</div>
</body>
</html>
