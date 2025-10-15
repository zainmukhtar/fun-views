package com.example.zain.funviews;

import java.util.Date;

/**
 * Created by Zain on 5/7/2016.
 */
public class LoginUser {

    private int LoginUserID;
    private int UserID;
    private String UserName;
    private String UserPassword;
    private String CurrentStatus;
    private String CreatedOn;

    public LoginUser()
    {

    }

    public LoginUser(int loginUserID, int userID, String userName, String userPassword, String currentStatus, String createdOn){
        this.LoginUserID = loginUserID;
        this.UserID = userID;
        this.UserPassword = userPassword;
        this.CurrentStatus = currentStatus;
        this.CreatedOn = createdOn;
        this.UserName = userName;

    }

    public int getLoginUserID() {
        return LoginUserID;
    }

    public void setLoginUserID(int loginUserID) {
        this.LoginUserID = loginUserID;
    }

    public int getUserID() {
        return UserID;
    }

    public void setUserID(int userID) {
        this.UserID = userID;
    }

    public String getUserName() {
        return UserName;
    }

    public void setUserName(String userEmail) {
        this.UserName = userEmail;
    }

    public String getUserPassword() {
        return UserPassword;
    }

    public void setUserPassword(String userPassword) {
        this.UserPassword = userPassword;
    }

    public String getCurrentStatus() {
        return CurrentStatus;
    }

    public void setCurrentStatus(String currentStatus) {
        this.CurrentStatus = currentStatus;
    }

    public String getCreatedOn() {
        return CreatedOn;
    }

    public void setCreatedOn(String createdOn) {
        this.CreatedOn = createdOn;
    }
}
