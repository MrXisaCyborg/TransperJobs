<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Post Job - TransperJobs</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <h1>Post a New Job</h1>

    <% if(request.getAttribute("error") != null) { %>
    <div class="error"><%= request.getAttribute("error") %></div>
    <% } %>

    <form action="post-job" method="post">
        <div class="form-group">
            <label>Job Title:</label>
            <input type="text" name="jobTitle" required>
        </div>

        <div class="form-group">
            <label>Promised CTC (in LPA):</label>
            <input type="number" step="0.01" name="promisedCtc" required>
        </div>

        <div class="form-group">
            <label>Location:</label>
            <input type="text" name="location" required>
        </div>

        <div class="form-group">
            <label>Job Description:</label>
            <textarea name="jobDescription" rows="6" required></textarea>
        </div>

        <button type="submit">Post Job</button>
        <a href="employer-dashboard" class="btn-secondary">Cancel</a>
    </form>
</div>
</body>
</html>
