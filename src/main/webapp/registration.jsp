<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>User Registration</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="css/login.css">
</head>
<body>
<div class="login-wrapper">
    <div class="login-card shadow-lg">
        <div class="text-center mb-4">
            <h2 class="title-text">Course Management</h2>
            <h4 class="subtitle-text">Register</h4>
        </div>

        <form action="${pageContext.request.contextPath}/register" method="post">
            <div class="input-group mb-3">
                <span class="input-group-text"><i class="bi bi-person-circle"></i></span>
                <input type="text" class="form-control" placeholder="Full Name" name="fullname" required>
            </div>

            <div class="input-group mb-3">
                <span class="input-group-text"><i class="bi bi-person"></i></span>
                <input type="text" class="form-control" placeholder="Username" name="username" required>
            </div>

            <div class="input-group mb-3">
                <span class="input-group-text"><i class="bi bi-lock"></i></span>
                <input type="password" class="form-control" placeholder="Password" name="password" required>
            </div>

            <div class="input-group mb-4">
                <span class="input-group-text"><i class="bi bi-shield-lock"></i></span>
                <select name="role" class="form-control" required>
                    <option value="">-- Select Role --</option>
                    <option value="student">Student</option>
                    <option value="teacher">Teacher</option>
                </select>
            </div>

            <button type="submit" class="btn btn-animated w-100 mb-3">
                <i class="bi bi-person-plus"></i> Register
            </button>

            <a href="index.jsp" class="btn btn-secondary w-100">Back to Login</a>

            <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-danger text-center mt-3">
                <%= request.getAttribute("error") %>
            </div>
            <% } %>
            <% if (request.getAttribute("success") != null) { %>
            <div class="alert alert-success text-center mt-3">
                <%= request.getAttribute("success") %>
            </div>
            <% } %>
        </form>
    </div>
</div>
</body>
</html>
