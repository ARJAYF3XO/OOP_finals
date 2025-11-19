package finals_draft_oop;

import java.sql.*;

// =================== DAO.JAVA ===================
public class DAO {

    private final String URL = "jdbc:mysql://localhost:3306/oop_finals";
    private final String USER = "root";
    private final String PASSWORD = "";

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Insert new user
    public boolean insertUser(User u) {
    String query = "INSERT INTO users (username, password, email, role) VALUES (?, ?, ?, ?)";
    try (Connection conn = connect();
         PreparedStatement stmt = conn.prepareStatement(query)) {

        stmt.setString(1, u.getUsername());
        stmt.setString(2, u.getPassword());
        stmt.setString(3, u.getEmail());
        stmt.setString(4, u.getRole()); // ✅ pass role as string

        int rows = stmt.executeUpdate();
        System.out.println(rows + " user(s) inserted.");
        return true;

    } catch (SQLException ex) {
        System.out.println("Error inserting user: " + ex.getMessage());
        return false;
    }
}

    // Login user
    public User loginUser(String username, String password) {
    String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
    try (Connection conn = connect();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, username);
        stmt.setString(2, password);

        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            int id = rs.getInt("id"); // DB column
            String email = rs.getString("email");
            String role = rs.getString("role");

            if ("ADMIN".equalsIgnoreCase(role))
                return new Admin_user(id, username, password, email);
            else
                return new Normal_user(id, username, password, email);
        }

    } catch (SQLException e) {
        System.out.println("Error logging in: " + e.getMessage());
    }

    return null;
}


    // Reset password by email
    public boolean resetPassword(String email, String newPassword) {
        String sql = "UPDATE users SET password = ? WHERE email = ?";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, newPassword);
            stmt.setString(2, email);

            int rows = stmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Error resetting password: " + e.getMessage());
            return false;
        }
    }
}
