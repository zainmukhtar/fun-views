package com.example.zain.funviews;

import java.util.Date;

/**
 * Created by Zain on 6/8/2016.
 */
public class Notification {

    private int NotificationID;
    private int ReviewID;
    private String Description;
    private java.sql.Date CreatedOn;

    public Notification() {
    }

    public Notification(int notificationID, int reviewID, String description, java.sql.Date createdOn) {
        NotificationID = notificationID;
        ReviewID = reviewID;
        Description = description;
        CreatedOn = createdOn;
    }

    public int getNotificationID() {
        return NotificationID;
    }

    public void setNotificationID(int notificationID) {
        NotificationID = notificationID;
    }

    public int getReviewID() {
        return ReviewID;
    }

    public void setReviewID(int reviewID) {
        ReviewID = reviewID;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }

    public Date getCreatedOn() {
        return CreatedOn;
    }

    public void setCreatedOn(java.sql.Date createdOn) {
        CreatedOn = createdOn;
    }
}
