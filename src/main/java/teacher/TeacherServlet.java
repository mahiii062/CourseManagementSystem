package teacher;

import database.DataBaseConnection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/teacher/*")
public class TeacherServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();
        if (path == null || "/dashboard".equals(path)) {
            showDashboard(req, resp);
        } else if ("/courseStudents".equals(path)) {
            showCourseStudents(req, resp);
        } else {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void showDashboard(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer teacherId = (Integer) req.getSession().getAttribute("userId");
        req.setAttribute("myCourses", getTeacherCourses(teacherId)); // always fetch courses
        req.getRequestDispatcher("/teacherDashboard.jsp").forward(req, resp);
    }

    private void showCourseStudents(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer teacherId = (Integer) req.getSession().getAttribute("userId");
        req.setAttribute("myCourses", getTeacherCourses(teacherId)); // fetch courses for dashboard

        String courseIdStr = req.getParameter("courseId");
        if (courseIdStr == null) {
            resp.sendRedirect(req.getContextPath() + "/teacher/dashboard");
            return;
        }
        int courseId = Integer.parseInt(courseIdStr);

        try (Connection conn = DataBaseConnection.getConnection()) {
            // Fetch students for this course
            String sql = "SELECT u.id, u.username, u.fullname FROM users u " +
                         "JOIN registrations r ON u.id = r.student_id WHERE r.course_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, courseId);
                try (ResultSet rs = ps.executeQuery()) {
                    req.setAttribute("students", rsToList(rs));
                }
            }

            // Fetch course info including credit
            try (PreparedStatement ps2 = conn.prepareStatement("SELECT id, title, credit FROM courses WHERE id=?")) {
                ps2.setInt(1, courseId);
                try (ResultSet rs2 = ps2.executeQuery()) {
                    if (rs2.next()) {
                        req.setAttribute("courseTitle", rs2.getString("title"));
                        req.setAttribute("courseCredit", rs2.getInt("credit"));
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        req.getRequestDispatcher("/teacherDashboard.jsp").forward(req, resp);
    }

    // helper method to get teacher's courses
    private List<Row> getTeacherCourses(Integer teacherId) {
        List<Row> courses = new ArrayList<>();
        if (teacherId == null) return courses;
        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT id, title, credit FROM courses WHERE teacher_id=?")) {
            ps.setInt(1, teacherId);
            try (ResultSet rs = ps.executeQuery()) {
                courses = rsToList(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return courses;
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

    public static class Row extends java.util.HashMap<String,Object> {}
}
