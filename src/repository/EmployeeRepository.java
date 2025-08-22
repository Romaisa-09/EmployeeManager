package repository;

import config.DBConfig;
import java.sql.*;

public class EmployeeRepository {

    private static final String INSERT_EMPLOYEE = "INSERT INTO employees (name, email) VALUES (?, ?)";
    private static final String GET_ALL_EMPLOYEES = "SELECT * FROM employees";
    private static final String GET_EMPLOYEE_BY_ID = "SELECT * FROM employees WHERE id = ?";
    private static final String UPDATE_EMPLOYEE = "UPDATE employees SET name = ?, email = ? WHERE id = ?";
    private static final String DELETE_EMPLOYEE = "DELETE FROM employees WHERE id = ?";

    public void insertEmployee(String name, String email) {
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(INSERT_EMPLOYEE)) {

            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.executeUpdate();
            System.out.println("✅ Employee added successfully.");

        } catch (SQLException e) {
            System.out.println("❌ Insert failed: " + e.getMessage());
        }
    }

    public void getAllEmployees() {
        try (Connection conn = DBConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(GET_ALL_EMPLOYEES)) {

            System.out.println("📋 All Employees:");
            while (rs.next()) {
                System.out.printf("ID: %d, Name: %s, Email: %s%n",
                        rs.getInt("id"), rs.getString("name"), rs.getString("email"));
            }

        } catch (SQLException e) {
            System.out.println("❌ Fetch all failed: " + e.getMessage());
        }
    }

    public void getEmployeeById(int id) {
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(GET_EMPLOYEE_BY_ID)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                System.out.printf("ID: %d, Name: %s, Email: %s%n",
                        rs.getInt("id"), rs.getString("name"), rs.getString("email"));
            } else {
                System.out.println("Employee not found.");
            }

        } catch (SQLException e) {
            System.out.println("❌ Fetch by ID failed: " + e.getMessage());
        }
    }

    public void updateEmployee(int id, String name, String email) {
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(UPDATE_EMPLOYEE)) {

            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setInt(3, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("✅ Employee updated successfully.");
            } else {
                System.out.println("⚠️ Employee not found.");
            }

        } catch (SQLException e) {
            System.out.println("❌ Update failed: " + e.getMessage());
        }
    }

    public void deleteEmployee(int id) {
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(DELETE_EMPLOYEE)) {

            pstmt.setInt(1, id);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("✅ Employee deleted successfully.");
            } else {
                System.out.println("⚠️ Employee not found.");
            }

        } catch (SQLException e) {
            System.out.println("❌ Delete failed: " + e.getMessage());
        }
    }
}
