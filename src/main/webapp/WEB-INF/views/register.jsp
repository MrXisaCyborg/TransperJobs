<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Register - TransperJobs</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <h1>TransperJobs - Register</h1>
    <% if(request.getAttribute("error") != null) { %>
    <div class="error"><%= request.getAttribute("error") %></div>
    <% } %>

    <form action="register" method="post">
        <div class="form-group">
            <label>Username:</label>
            <input type="text" name="username" required>
        </div>

        <div class="form-group">
            <label>Email:</label>
            <input type="email" name="email" required>
        </div>

        <div class="form-group">
            <label>Password:</label>
            <input type="password" name="password" required>
        </div>

        <div class="form-group">
            <label>User Type:</label>
            <select name="userType" id="userType" onchange="toggleCompanyField()">
                <option value="employee">Employee</option>
                <option value="employer">Employer</option>
            </select>
        </div>

        <div class="form-group" id="companyField" style="display:none;">
            <label>Company Name:</label>
            <input type="text" name="companyName">
        </div>

        <button type="submit">Register</button>
    </form>

    <p>Already have an account? <a href="login">Login here</a></p>
</div>

<script>
    function toggleCompanyField() {
        var userType = document.getElementById("userType").value;
        var companyField = document.getElementById("companyField");
        if(userType === "employer") {
            companyField.style.display = "block";
        } else {
            companyField.style.display = "none";
        }
    }
</script>
</body>
</html>
