package com.example.zain.funviews;

import java.util.Date;

/**
 * Created by Zain on 5/8/2016.
 */
public class Test {

    private UserTemp User;
    private int LoginUserID;
    private int UserID;
    private String UserName;
    private String UserPassword;
    private String CurrentStatus;
    private String CreatedOn;
    public Test()
    {

    }

    public Test(UserTemp user, int loginUserID, int userID, String userName, String userPassword, String currentStatus, String createdOn) {
        User = user;
        LoginUserID = loginUserID;
        UserID = userID;
        UserName = userName;
        UserPassword = userPassword;
        CurrentStatus = currentStatus;
        CreatedOn = createdOn;
    }

    public UserTemp getUser() {
        return User;
    }

    public void setUser(UserTemp user) {
        User = user;
    }

    public int getLoginUserID() {
        return LoginUserID;
    }

    public void setLoginUserID(int loginUserID) {
        LoginUserID = loginUserID;
    }

    public int getUserID() {
        return UserID;
    }

    public void setUserID(int userID) {
        UserID = userID;
    }

    public String getUserName() {
        return UserName;
    }

    public void setUserName(String userName) {
        UserName = userName;
    }

    public String getUserPassword() {
        return UserPassword;
    }

    public void setUserPassword(String userPassword) {
        UserPassword = userPassword;
    }

    public String getCurrentStatus() {
        return CurrentStatus;
    }

    public void setCurrentStatus(String currentStatus) {
        CurrentStatus = currentStatus;
    }

    public String getCreatedOn() {
        return CreatedOn;
    }

    public void setCreatedOn(String createdOn) {
        CreatedOn = createdOn;
    }
}
