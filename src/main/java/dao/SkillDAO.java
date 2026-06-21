package dao;

import db.DBConnection;
import model.Skill;
import java.sql.*;
import java.util.*;

public class SkillDAO {

    // ADD SKILL - called from AddSkillController
    public boolean addSkill(int userId, String skillName, String description, int hours) {
        String sql = "INSERT INTO skills (user_id, skill_name, description, available_hours) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setString(2, skillName);
            ps.setString(3, description);
            ps.setInt(4, hours);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // BROWSE SKILLS - called from BrowseSkillsController
    // Returns all skills except the logged-in user's own
    public List<Skill> getAllSkills(int currentUserId) {
        List<Skill> skills = new ArrayList<>();
        String sql = "SELECT s.*, u.name as owner_name FROM skills s " +
                     "JOIN users u ON s.user_id = u.id " +
                     "WHERE s.user_id != ? AND s.is_available = TRUE";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, currentUserId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                skills.add(new Skill(
                    rs.getInt("id"), rs.getInt("user_id"),
                    rs.getString("skill_name"), rs.getString("description"),
                    rs.getInt("available_hours"), rs.getString("owner_name")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return skills;
    }
}
