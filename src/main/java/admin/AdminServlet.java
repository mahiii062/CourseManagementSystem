package admin;

import database.DataBaseConnection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/admin/*")
public class AdminServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();
        if (path == null || "/dashboard".equals(path)) {
            listCourses(req, resp);
        } else if ("/new".equals(path)) {
            listTeachersForAssign(req, resp);
        } else {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void listTeachersForAssign(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT id, username, fullname FROM users WHERE role='teacher'")) {
            try (ResultSet rs = ps.executeQuery()) {
                req.setAttribute("teachers", rsToList(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        req.getRequestDispatcher("/adminDashboard.jsp").forward(req, resp);
    }

    private void listCourses(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try (Connection conn = DataBaseConnection.getConnection()) {
            String sql = "SELECT c.id, c.title, c.description, c.credit, u.fullname as teacher " +
                         "FROM courses c LEFT JOIN users u ON c.teacher_id = u.id";
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                req.setAttribute("courses", rsToList(rs));
            }
            // also pass teachers for assignment form
            try (PreparedStatement ps2 = conn.prepareStatement("SELECT id, fullname FROM users WHERE role='teacher'");
                 ResultSet rs2 = ps2.executeQuery()) {
                req.setAttribute("teachers", rsToList(rs2));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        req.getRequestDispatcher("/adminDashboard.jsp").forward(req, resp);
    }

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

    // simple map-like holder
    public static class Row extends java.util.HashMap<String,Object> {}

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // creating course
        String title = req.getParameter("title");
        String description = req.getParameter("description");
        String teacherId = req.getParameter("teacher_id"); // may be null
        String creditStr = req.getParameter("credit");
        int credit = (creditStr != null && !creditStr.isEmpty()) ? Integer.parseInt(creditStr) : 3; // default 3

        try (Connection conn = DataBaseConnection.getConnection()) {
            String sql = "INSERT INTO courses (title, description, credit, teacher_id) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, title);
                ps.setString(2, description);
                ps.setInt(3, credit);

                if (teacherId == null || teacherId.isEmpty()) {
                    ps.setNull(4, Types.INTEGER);
                } else {
                    ps.setInt(4, Integer.parseInt(teacherId));
                }
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        resp.sendRedirect(req.getContextPath() + "/admin/dashboard");
    }
}
