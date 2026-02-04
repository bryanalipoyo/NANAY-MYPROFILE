/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package config;

/**
 *
 * @author bryan
 */
public class session {
    private static int userId;
    private static String email;
    private static String role;
    private static String status;

    public static void setSession(int id, String userEmail, String userRole, String userStatus) {
        userId = id;
        email = userEmail;
        role = userRole;
        status = userStatus;
    }

    public static int getUserId() {
        return userId;
    }

    public static String getEmail() {
        return email;
    }

    public static String getRole() {
        return role;
    }

    public static String getStatus() {
        return status;
    }

    public static void clearSession() {
        userId = 0;
        email = null;
        role = null;
        status = null;
    }

}
