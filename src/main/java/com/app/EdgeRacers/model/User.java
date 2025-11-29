package com.app.EdgeRacers.model;

public class User {
    public int id;
    private String username;
    private String password;
    public String name;
    public String profilePic;
    public int teamId;

    public User (int id, String username, String password, String name, String profilePic, int teamId)
    {
        this.id = id;
        this.username = username;
        this.password = password;
        this.name = name;
        this.profilePic = profilePic;
        this.teamId = teamId;
    }
}
