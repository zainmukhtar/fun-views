package com.example.zain.funviews;

/**
 * Created by Zain on 4/24/2016.
 */
public class UserTemp {

    public int UserID;
    public String FullName;
    public String UserEmail;
    public String UserProfilePicturePath;
    public LoginUser[] LoginUsers;

    public UserTemp() {
        this.UserID = -1;
        this.FullName = null;
        this.UserEmail = null;
        this.UserProfilePicturePath = null;
        LoginUsers = null;
    }

    public UserTemp(int id, String name, String email, String picPath, LoginUser loginUser) {
        this.UserID = id;
        this.FullName = name;
        this.UserEmail = email;
        this.UserProfilePicturePath = picPath;
        LoginUsers = new LoginUser[1];
        LoginUsers[0] = new LoginUser();
        LoginUsers[0] = loginUser;
    }

    public int getId() {
        return UserID;
    }

    public void setId(int id) {
        this.UserID = id;
    }

    public String getName() {
        return FullName;
    }

    public void setName(String name) {
        this.FullName = name;
    }

    public String getEmail() {
        return UserEmail;
    }

    public void setEmail(String email) {
        this.UserEmail = UserEmail;
    }

    public String getPicPath() {
        return UserProfilePicturePath;
    }

    public void setPicPath(String picPath) {
        this.UserProfilePicturePath = picPath;
    }
}
