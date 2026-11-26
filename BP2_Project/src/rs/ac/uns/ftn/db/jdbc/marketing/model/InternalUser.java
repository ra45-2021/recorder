package rs.ac.uns.ftn.db.jdbc.marketing.model;

public class InternalUser {
    private Integer userId;
    private String role;
    private String firstName;
    private String lastName;

    public InternalUser() {}
    public InternalUser(Integer userId, String role, String firstName, String lastName) {
        this.userId = userId;
        this.role = role;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    @Override
    public String toString() {
        return "InternalUser [USER_ID=" + userId + ", ROLE=" + role + ", FIRST_NAME=" + firstName + ", LAST_NAME=" + lastName + "]";
    }
}
