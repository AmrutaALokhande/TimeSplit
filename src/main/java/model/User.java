package model;

public class User {
    private int id;
    private String name;
    private String email;
    private int totalCredits;
    private String profileImage;

    public User(int id, String name, String email, int totalCredits, String string) {
        this.id = id; this.name = name;
        this.email = email; this.totalCredits = totalCredits;
        this.profileImage = profileImage;
    }
    
    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getTotalCredits() { return totalCredits; }
    public String getProfileImage() { return profileImage; }
    public void setProfileImage(String profileImage) { this.profileImage = profileImage; }
}
