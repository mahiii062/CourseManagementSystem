package authentication;

import database.DataBaseConnection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet("/register")
public class RegistrationServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String fullname = req.getParameter("fullname");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String role = req.getParameter("role");

        if (fullname == null || username == null || password == null || role == null ||
                fullname.isEmpty() || username.isEmpty() || password.isEmpty() || role.isEmpty()) {
            req.setAttribute("error", "All fields are required!");
            req.getRequestDispatcher("/registration.jsp").forward(req, resp);
            return;
        }

        try (Connection conn = DataBaseConnection.getConnection()) {
            // Check duplicate username
            String checkSql = "SELECT id FROM users WHERE username=?";
            try (PreparedStatement check = conn.prepareStatement(checkSql)) {
                check.setString(1, username);
                try (ResultSet rs = check.executeQuery()) {
                    if (rs.next()) {
                        req.setAttribute("error", "Username already exists!");
                        req.getRequestDispatcher("/registration.jsp").forward(req, resp);
                        return;
                    }
                }
            }

            // Insert user
            String sql = "INSERT INTO users (username, password, role, fullname) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, username);
                ps.setString(2, password);
                ps.setString(3, role);
                ps.setString(4, fullname);
                ps.executeUpdate();
            }

            req.setAttribute("success", "Registration successful! You can now login.");
            req.getRequestDispatcher("/registration.jsp").forward(req, resp);

        } catch (SQLException e) {
            e.printStackTrace();
            req.setAttribute("error", "Database error occurred.");
            req.getRequestDispatcher("/registration.jsp").forward(req, resp);
        }
    }

    // Just show registration page if GET
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/registration.jsp").forward(req, resp);
    }
}
