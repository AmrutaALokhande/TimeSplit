package dao;//data access object

import db.DBConnection;
import java.sql.*;
import java.util.*;

public class RequestDAO {

    // Send a request - from browseSkills.java when user clicks Request button
    public boolean sendRequest(int skillId, int fromUserId, int toUserId) {
        String sql = "INSERT INTO requests (skill_id, from_user_id, to_user_id) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, skillId);
            ps.setInt(2, fromUserId);
            ps.setInt(3, toUserId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Called from myRequests.java - requests others sent TO me
    public List<Map<String, String>> getReceivedRequests(int userId) {
        List<Map<String, String>> list = new ArrayList<>();
        String sql = "SELECT r.id, r.status, s.skill_name, u.name as from_name " +
                     "FROM requests r JOIN skills s ON r.skill_id = s.id " +
                     "JOIN users u ON r.from_user_id = u.id " +
                     "WHERE r.to_user_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, String> row = new HashMap<>();
                row.put("id", rs.getString("id"));
                row.put("skillName", rs.getString("skill_name"));
                row.put("fromName", rs.getString("from_name"));
                row.put("status", rs.getString("status"));
                list.add(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Called from myRequests.java - requests I sent TO others
    public List<Map<String, String>> getSentRequests(int userId) {
        List<Map<String, String>> list = new ArrayList<>();
        String sql = "SELECT r.id, r.status, s.skill_name, u.name as to_name " +
                     "FROM requests r JOIN skills s ON r.skill_id = s.id " +
                     "JOIN users u ON r.to_user_id = u.id " +
                     "WHERE r.from_user_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, String> row = new HashMap<>();
                row.put("id", rs.getString("id"));
                row.put("skillName", rs.getString("skill_name"));
                row.put("toName", rs.getString("to_name"));
                row.put("status", rs.getString("status"));
                list.add(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Called when user clicks "Complete" button in myRequests.java
    public boolean markComplete(int requestId) {
        String sql = "UPDATE requests SET status = 'complete' WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, requestId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}