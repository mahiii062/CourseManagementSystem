<%@ page import="java.util.*" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String fullname = (String) session.getAttribute("fullname");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-light bg-white shadow-sm mb-4">
    <div class="container-fluid">
        <a class="navbar-brand fw-bold text-danger" href="#">
            <i class="bi bi-shield-lock"></i> Admin Dashboard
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
    <!-- Course List -->
    <div class="card mb-4">
        <div class="card-header bg-danger text-white">
            <h5 class="mb-0"><i class="bi bi-list-ul"></i> All Courses</h5>
        </div>
        <div class="card-body p-0">
            <table class="table table-bordered mb-0">
                <thead class="table-light">
                <tr>
                    <th>Title</th>
                    <th>Description</th>
                    <th>Credit</th> <!-- ✅ New -->
                    <th>Teacher</th>
                </tr>
                </thead>
                <tbody>
                <%
                    List courses = (List) request.getAttribute("courses");
                    if (courses != null) {
                        for (Object o : courses) {
                            Map row = (Map) o;
                %>
                <tr>
                    <td><%= row.get("title") %></td>
                    <td><%= row.get("description") %></td>
                    <td><%= row.get("credit") %></td> <!-- ✅ New -->
                    <td><%= row.get("teacher") %></td>
                </tr>
                <%      }
                    } else { %>
                <tr><td colspan="4">No courses</td></tr>
                <% } %>
                </tbody>
            </table>
        </div>
    </div>

    <!-- Create Course -->
    <div class="card">
        <div class="card-header bg-secondary text-white">
            <h5 class="mb-0"><i class="bi bi-plus-circle"></i> Create New Course</h5>
        </div>
        <div class="card-body">
            <form method="post" action="<%= request.getContextPath()%>/admin">
                <div class="mb-3">
                    <label class="form-label">Title</label>
                    <input name="title" class="form-control" required/>
                </div>
                <div class="mb-3">
                    <label class="form-label">Description</label>
                    <textarea name="description" class="form-control"></textarea>
                </div>
                <div class="mb-3">
                    <label class="form-label">Credit</label> <!-- ✅ New -->
                    <input type="number" name="credit" class="form-control" required min="1" max="6"/>
                </div>
                <div class="mb-3">
                    <label class="form-label">Assign Teacher</label>
                    <select name="teacher_id" class="form-select">
                        <option value="">-- none --</option>
                        <% List teachers = (List) request.getAttribute("teachers");
                           if (teachers != null) {
                               for (Object t : teachers) {
                                   Map tr = (Map) t;
                        %>
                        <option value="<%= tr.get("id") %>"><%= tr.get("fullname") %></option>
                        <%   }
                           } %>
                    </select>
                </div>
                <button class="btn btn-success w-100">
                    <i class="bi bi-check-circle"></i> Create Course
                </button>
            </form>
        </div>
    </div>
</div>
</body>
</html>
