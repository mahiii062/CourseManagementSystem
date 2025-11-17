package student;

import database.DataBaseConnection;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/student/*")
public class StudentServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();
        if (path == null || "/dashboard".equals(path)) {
            showDashboard(req, resp);
        } else {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void showDashboard(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer userId = (Integer) req.getSession().getAttribute("userId");
        if (userId == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }
        try (Connection conn = DataBaseConnection.getConnection()) {
            // 1️⃣ All courses
            try (PreparedStatement ps = conn.prepareStatement(
                    "SELECT id, title, credit FROM courses")) {
                try (ResultSet rs = ps.executeQuery()) {
                    req.setAttribute("allCourses", rsToList(rs));
                }
            }

            // 2️⃣ Student's registered courses
            String sql = "SELECT c.id, c.title, c.credit, u.fullname as teacher " +
                         "FROM courses c " +
                         "JOIN registrations r ON c.id = r.course_id " +
                         "LEFT JOIN users u ON c.teacher_id = u.id " +
                         "WHERE r.student_id = ?";
            try (PreparedStatement ps2 = conn.prepareStatement(sql)) {
                ps2.setInt(1, userId);
                try (ResultSet rs2 = ps2.executeQuery()) {
                    req.setAttribute("myCourses", rsToList(rs2));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        req.getRequestDispatcher("/studentDashboard.jsp").forward(req, resp);
    }

    // Enroll a course
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String courseIdStr = req.getParameter("course_id");
        Integer userId = (Integer) req.getSession().getAttribute("userId");

        if (courseIdStr != null && userId != null) {
            int courseId = Integer.parseInt(courseIdStr);
            try (Connection conn = DataBaseConnection.getConnection()) {
                // check if already registered
                try (PreparedStatement check = conn.prepareStatement(
                        "SELECT id FROM registrations WHERE student_id=? AND course_id=?")) {
                    check.setInt(1, userId);
                    check.setInt(2, courseId);
                    try (ResultSet rs = check.executeQuery()) {
                        if (!rs.next()) { // not registered
                            try (PreparedStatement insert = conn.prepareStatement(
                                    "INSERT INTO registrations (student_id, course_id) VALUES (?, ?)")) {
                                insert.setInt(1, userId);
                                insert.setInt(2, courseId);
                                insert.executeUpdate();
                            }
                        }
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        resp.sendRedirect(req.getContextPath() + "/student/dashboard");
    }

    // Utility to convert ResultSet to List<Map>
    private List<Row> rsToList(ResultSet rs) throws SQLException {
        List<Row> list = new ArrayList<>();
        ResultSetMetaData md = rs.getMetaData();
        int cols = md.getColumnCount();
        while (rs.next()) {
            Row r = new Row();
            for (int i = 1; i <= cols; i++) {
                r.put(md.getColumnLabel(i), rs.getObject(i));
            }
            list.add(r);
        }
        return list;
    }

    public static class Row extends java.util.HashMap<String,Object> {}
}
