package com.example.zain.funviews;

//import android.provider.ContactsContract;

import java.util.Date;

/**
 * Created by Zain on 6/4/2016.
 */
public class Review {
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



    public Review() {
        ReviewID = 0;
        ReviewTitle = null;
        ReviewTags = null;
        ReviewStatus = null;
        ReviewLikes = 0;
        ReviewDislikes = 0;
        CreatedOn = null;
        Longitude = 0;
        Latitude = 0;
        UserID = 0;
    }

    public Review(int reviewID, String reviewTitle, String reviewTags, String reviewStatus, int reviewLikes, int reviewDislikes,String createdOn, int userID, String reviewDescription, float longitude, float latitude) {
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

    public double getLongitude() {
        return Longitude;
    }

    public void setLongitude(float longitude) {
        Longitude = longitude;
    }

    public double getLatitude() {
        return Latitude;
    }

    public void setLatitude(float latitude) {
        Latitude = latitude;
    }
}
