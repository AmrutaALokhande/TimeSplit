package model;

public class Skill {
    private int id, userId, availableHours;
    private String skillName, description, ownerName;

    public Skill(int id, int userId, String skillName, String description, int availableHours, String ownerName) {
        this.id = id; this.userId = userId; this.skillName = skillName;
        this.description = description; this.availableHours = availableHours;
        this.ownerName = ownerName;
    }
    public int getId() { return id; }
    public int getUserId() { return userId; }
    public String getSkillName() { return skillName; }
    public String getDescription() { return description; }
    public int getAvailableHours() { return availableHours; }
    public String getOwnerName() { return ownerName; }
}
