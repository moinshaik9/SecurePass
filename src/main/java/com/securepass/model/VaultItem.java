package com.securepass.model;

public class VaultItem {

    private int id;
    private String site;
    private String username;
    private String password;

    public VaultItem(int id, String site, String username, String password) {
        this.id = id;
        this.site = site;
        this.username = username;
        this.password = password;
    }

    public int getId() { return id; }
    public String getSite() { return site; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
}
