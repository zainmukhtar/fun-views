package com.example.zain.funviews;

/**
 * Created by Zain on 4/24/2016.
 */
public class User {

    private int id;
    private String name;
    private String email;
    private String picPath;

    public User() {
        this.id = id;
        this.name = name;
        this.email = email;
        this.picPath = picPath;
    }

    public User(int id, String name, String email, String picPath) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.picPath = picPath;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPicPath() {
        return picPath;
    }

    public void setPicPath(String picPath) {
        this.picPath = picPath;
    }
}
