package com.example.zain.funviews;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.widget.EditText;
import android.widget.TextView;

public class ReviewDetail extends AppCompatActivity {

    private TextView tvTitle;
    private TextView tvTags;
    private TextView tvDescription;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_review_detail);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        tvTitle = (TextView) findViewById(R.id.reviewtitle);
        tvTags= (TextView) findViewById(R.id.tags);
        tvDescription = (TextView) findViewById(R.id.description);

        Intent intent = getIntent();
        String title = intent.getStringExtra("ReviewTitle");
        String tags = intent.getStringExtra("ReviewTags");
        String description = intent.getStringExtra("ReviewDescription");

        tvTitle.setText(title);
        tvTags.setText(tags);
        tvDescription.setText(description);
    }

}
