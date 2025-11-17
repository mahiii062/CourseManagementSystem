<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Course Management System - Login</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="css/login.css">
</head>
<body>
<div class="login-wrapper">
    <div class="login-card shadow-lg">
        <div class="text-center mb-4">
            <h2 class="title-text">Course Management</h2>
            <h4 class="subtitle-text">Login</h4>
        </div>

        <form action="${pageContext.request.contextPath}/login" method="post">
            <div class="input-group mb-3">
                <span class="input-group-text"><i class="bi bi-person"></i></span>
                <input type="text" class="form-control" placeholder="Username" name="username" required>
            </div>

            <div class="input-group mb-3">
                <span class="input-group-text"><i class="bi bi-lock"></i></span>
                <input type="password" class="form-control" placeholder="Password" name="password" required>
            </div>

            <div class="d-flex justify-content-between align-items-center mb-3">
                <div class="form-check">
                    <input class="form-check-input" type="checkbox" id="rememberMe">
                    <label class="form-check-label small-text" for="rememberMe">Remember Me</label>
                </div>
            </div>

            <button type="submit" class="btn btn-animated w-100 mb-3">
                <i class="bi bi-box-arrow-in-right"></i> Login
            </button>

            <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-danger text-center">
                <%= request.getAttribute("error") %>
            </div>
            <% } %>

            <p class="small-text text-center mt-3">
                Demo Accounts: admin1/admin123 | teach1/teach123 | stud1/stud123
            </p>
            <p class="text-center mt-2">
                Don’t have an account? 
                <a href="registration.jsp" class="register-link">Register here</a>
            </p>
        </form>
    </div>
</div>
</body>
</html>
