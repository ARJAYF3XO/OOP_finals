/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finals_draft_oop;

/**
 *
 * @author Rosalie
 */
abstract class User {
    
    protected int userId;
    protected String username;
    protected String password;
    protected String email;
    protected String role; // ADMIN or USER
    
    public User () {
        this.userId = 0;
        this.username = "";
        this.password = "";
        this.email = "";
        this.role = "USER";
    }
    
    // getters
    public int getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    
    // setters
    public void setUserId(int val) { this.userId = val; }
    public void setUsername(String val) { this.username = val; }
    public void setPassword(String val) { this.password = val; }
    public void setEmail(String val) { this.email = val; }
    public void setRole(String val) { this.role = val; }
    
    public boolean isAdmin() {
        return "ADMIN".equalsIgnoreCase(role);
    }
}
