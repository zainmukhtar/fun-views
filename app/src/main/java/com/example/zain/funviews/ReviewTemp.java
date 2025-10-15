package com.example.zain.funviews;

import com.google.gson.annotations.SerializedName;

import java.util.Date;

/**
 * Created by Zain on 6/8/2016.
 */
public class ReviewTemp {

    private int ReviewID;
    private String ReviewTitle;
    private String ReviewTags;
    private String ReviewDescription;
    private String ReviewStatus;
    private int ReviewLikes;
    private int ReviewDislikes;
    private String CreatedOn;
    private float Longitude;
    private float Latitude;
    private int UserID;
//    private Notification[] Notifications;
//    private UserTemp User;
    private ReviewUser User;


    public ReviewTemp() {
    }

    public ReviewTemp(int reviewID, String reviewTitle, String reviewTags, String reviewDescription, String reviewStatus, int reviewLikes, int reviewDislikes, String createdOn, float longitude, float latitude, int userID, Review[] reviews, ReviewUser user) {
        ReviewID = reviewID;
        ReviewTitle = reviewTitle;
        ReviewTags = reviewTags;
        ReviewDescription = reviewDescription;
        ReviewStatus = reviewStatus;
        ReviewLikes = reviewLikes;
        ReviewDislikes = reviewDislikes;
        CreatedOn = createdOn;
        Longitude = longitude;
        Latitude = latitude;
        UserID = userID;
//        Notifications = notifications;
        User = user;
//        Reviews=reviews;
    }

    public int getReviewID() {
        return ReviewID;
    }

    public void setReviewID(int reviewID) {
        ReviewID = reviewID;
    }

    public String getReviewTitle() {
        return ReviewTitle;
    }

    public void setReviewTitle(String reviewTitle) {
        ReviewTitle = reviewTitle;
    }

    public String getReviewTags() {
        return ReviewTags;
    }

    public void setReviewTags(String reviewTags) {
        ReviewTags = reviewTags;
    }

    public String getReviewDescription() {
        return ReviewDescription;
    }

    public void setReviewDescription(String reviewDescription) {
        ReviewDescription = reviewDescription;
    }

    public String getReviewStatus() {
        return ReviewStatus;
    }

    public void setReviewStatus(String reviewStatus) {
        ReviewStatus = reviewStatus;
    }

    public int getReviewLikes() {
        return ReviewLikes;
    }

    public void setReviewLikes(int reviewLikes) {
        ReviewLikes = reviewLikes;
    }

    public int getReviewDislikes() {
        return ReviewDislikes;
    }

    public void setReviewDislikes(int reviewDislikes) {
        ReviewDislikes = reviewDislikes;
    }

    public String getCreatedOn() {
        return CreatedOn;
    }

    public void setCreatedOn(String createdOn) {
        CreatedOn = createdOn;
    }

    public float getLongitude() {
        return Longitude;
    }

    public void setLongitude(float longitude) {
        Longitude = longitude;
    }

    public float getLatitude() {
        return Latitude;
    }

    public void setLatitude(float latitude) {
        Latitude = latitude;
    }

    public int getUserID() {
        return UserID;
    }

    public void setUserID(int userID) {
        UserID = userID;
    }/*

    public Notification[] getNotifications() {
        return Notifications;
    }

    public void setNotifications(Notification[] notifications) {
        Notifications = notifications;
    }*/

    public ReviewUser getUser() {
        return User;
    }

    public void setUser(ReviewUser user) {
        User = user;
    }

    /*public Review[] getReviews() {
        return Reviews;
    }

    public void setReviews(Review[] reviews) {
        Reviews = reviews;
    }*/
}
