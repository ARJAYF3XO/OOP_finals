/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finals_draft_oop_no_database;

/**
 *
 * @author Rosalie
 */
class Admin_user extends User {
    public Admin_user(int id, String username, String password, String email) {
        this.userId = id;
        this.username = username;
        this.password = password;
        this.email = email;
        this.role = "ADMIN";
    }
}
    