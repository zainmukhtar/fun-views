package com.example.zain.funviews;

/**
 * Created by Zain on 6/11/2016.
 */
public class ReviewUser extends UserTemp {

    private Review[] Reviews;

    public ReviewUser()
    {

    }

    public ReviewUser(Review[] reviews) {
        Reviews = reviews;
    }

    public Review[] getReviews() {
        return Reviews;
    }

    public void setReviews(Review[] reviews) {
        Reviews = reviews;
    }
}
