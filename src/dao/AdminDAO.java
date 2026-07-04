package dao;

import dto.Admin;

public class AdminDAO {

    private Admin admin;

    // Save Admin
    public void setAdmin(Admin admin) {
        this.admin = admin;
    }

    // Get Admin
    public Admin getAdmin() {
        return admin;
    }
}