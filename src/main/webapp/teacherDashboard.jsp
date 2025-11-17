<%@ page import="java.util.*" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String fullname = (String) session.getAttribute("fullname");
    String selectedCourse = (String) request.getAttribute("courseTitle");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Teacher Dashboard</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-light bg-white shadow-sm mb-4">
    <div class="container-fluid">
        <a class="navbar-brand fw-bold text-success" href="#">
            <i class="bi bi-person-workspace"></i> Teacher Dashboard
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

    <!-- Assigned Courses -->
    <div class="card mb-4">
        <div class="card-header bg-success text-white">
            <h5 class="mb-0"><i class="bi bi-journal-bookmark"></i> Your Assigned Courses</h5>
        </div>
        <div class="card-body p-0">
            <table class="table table-hover mb-0">
                <thead class="table-light">
                    <tr>
                        <th>Title</th>
                        <th>Credit</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                <%
                    List myCourses = (List) request.getAttribute("myCourses");
                    if (myCourses != null) {
                        for (Object o : myCourses) {
                            Map r = (Map) o;
                            boolean isSelected = selectedCourse != null && selectedCourse.equals(r.get("title"));
                %>
                <tr class="<%= isSelected ? "table-primary" : "" %>">
                    <td><%= r.get("title") %></td>
                    <td><%= r.get("credit") %></td>
                    <td>
                        <a class="btn btn-info btn-sm" href="<%= request.getContextPath()%>/teacher/courseStudents?courseId=<%= r.get("id") %>">
                            <i class="bi bi-people"></i> View Students
                        </a>
                    </td>
                </tr>
                <%  }
                    } else { %>
                <tr><td colspan="3">No courses assigned</td></tr>
                <% } %>
                </tbody>
            </table>
        </div>
    </div>

    <!-- Students for Selected Course -->
    <% List students = (List) request.getAttribute("students");
       if (students != null && !students.isEmpty()) { %>
       <div class="card">
           <div class="card-header bg-primary text-white">
               <h5 class="mb-0">
                   <i class="bi bi-people-fill"></i> Students for: <%= request.getAttribute("courseTitle") %> 
                   (Credit: <%= request.getAttribute("courseCredit") %>)
               </h5>
           </div>
           <div class="card-body p-0">
               <table class="table table-striped mb-0">
                   <thead><tr><th>Username</th><th>Fullname</th></tr></thead>
                   <tbody>
                   <% for (Object s : students) {
                        Map st = (Map) s; %>
                       <tr>
                           <td><%= st.get("username") %></td>
                           <td><%= st.get("fullname") %></td>
                       </tr>
                   <% } %>
                   </tbody>
               </table>
           </div>
       </div>
    <% } %>

</div>
</body>
</html>
