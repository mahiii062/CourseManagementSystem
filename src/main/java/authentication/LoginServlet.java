package authentication;

import database.DataBaseConnection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        try (Connection conn = DataBaseConnection.getConnection()) {
            String sql = "SELECT id, username, role, fullname FROM users WHERE username = ? AND password = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, username);
                ps.setString(2, password);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        int id = rs.getInt("id");
                        String role = rs.getString("role");
                        String fullname = rs.getString("fullname");

                        HttpSession session = req.getSession(true);
                        session.setAttribute("userId", id);
                        session.setAttribute("username", username);
                        session.setAttribute("role", role);
                        session.setAttribute("fullname", fullname);

                        // redirect based on role
                        if ("admin".equals(role)) {
                            resp.sendRedirect(req.getContextPath() + "/admin/dashboard");
                        } else if ("teacher".equals(role)) {
                            resp.sendRedirect(req.getContextPath() + "/teacher/dashboard");
                        } else {
                            resp.sendRedirect(req.getContextPath() + "/student/dashboard");
                        }
                        return;
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            req.setAttribute("error", "Database error.");
        }
        req.setAttribute("error", "Invalid username or password.");
        req.getRequestDispatcher("/index.jsp").forward(req, resp);
    }

    // allow GET -> login page
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.sendRedirect(req.getContextPath() + "/index.jsp");
    }
}
