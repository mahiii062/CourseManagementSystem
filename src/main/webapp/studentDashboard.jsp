<%@ page import="java.util.*" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String fullname = (String) session.getAttribute("fullname");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Student Dashboard</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-light bg-white shadow-sm mb-4">
    <div class="container-fluid">
        <a class="navbar-brand fw-bold text-primary" href="#">
            <i class="bi bi-mortarboard"></i> Student Dashboard
        </a>
        <div class="d-flex">
            <span class="me-3">Welcome, <b><%= fullname %></b></span>
            <a href="<%= request.getContextPath()%>/logout" class="btn btn-outline-danger btn-sm">
                <i class="bi bi-box-arrow-right"></i> Logout
            </a>
        </div>
    </div>
</nav>

<div class="container">
    <!-- My Registered Courses -->
    <div class="card mb-4 shadow-sm">
        <div class="card-header bg-primary text-white">
            <h5 class="mb-0"><i class="bi bi-journal-check"></i> Your Registered Courses</h5>
        </div>
        <div class="card-body p-0">
            <table class="table table-hover mb-0">
                <thead class="table-primary">
                <tr>
                    <th>Title</th>
                    <th>Credit</th>
                    <th>Teacher</th>
                </tr>
                </thead>
                <tbody>
                <%
                    List myCourses = (List) request.getAttribute("myCourses");
                    if (myCourses != null && !myCourses.isEmpty()) {
                        for (Object o : myCourses) {
                            Map r = (Map) o;
                %>
                <tr>
                    <td><%= r.get("title") %></td>
                    <td><%= r.get("credit") %></td>
                    <td><%= r.get("teacher") != null ? r.get("teacher") : "Not Assigned" %></td>
                </tr>
                <%      }
                    } else { %>
                <tr><td colspan="3" class="text-center">No registered courses</td></tr>
                <% } %>
                </tbody>
            </table>
        </div>
    </div>

    <!-- All Courses (Register) -->
    <div class="card shadow-sm">
        <div class="card-header bg-secondary text-white">
            <h5 class="mb-0"><i class="bi bi-list-ul"></i> All Courses (Available to Register)</h5>
        </div>
        <div class="card-body p-0">
            <table class="table table-striped mb-0">
                <thead class="table-secondary">
                <tr>
                    <th>Title</th>
                    <th>Credit</th>
                    <th>Action</th>
                </tr>
                </thead>
                <tbody>
                <%
                    List allCourses = (List) request.getAttribute("allCourses");
                    if (allCourses != null && !allCourses.isEmpty()) {
                        for (Object o : allCourses) {
                            Map r = (Map) o;
                %>
                <tr>
                    <td><%= r.get("title") %></td>
                    <td><%= r.get("credit") %></td>
                    <td>
                        <form method="post" action="<%= request.getContextPath()%>/student" style="display:inline">
                            <input type="hidden" name="course_id" value="<%= r.get("id") %>"/>
                            <button class="btn btn-success btn-sm">
                                <i class="bi bi-plus-circle"></i> Register
                            </button>
                        </form>
                    </td>
                </tr>
                <%      }
                    } else { %>
                <tr><td colspan="3" class="text-center">No courses available</td></tr>
                <% } %>
                </tbody>
            </table>
        </div>
    </div>
</div>
</body>
</html>
