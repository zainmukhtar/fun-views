package com.example.zain.funviews;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.support.v4.app.ActivityCompat;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.google.gson.Gson;

import org.json.JSONException;
import org.json.JSONObject;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class CreateReview extends AppCompatActivity implements LocationListener {

    LocationManager locationManager;
    String provider;

    private EditText etTitle;
    private EditText etTags;
    private EditText etDescription;
    private Button btnReview;
    private TextView textLatitude;
    private TextView textLongitude;
    private ImageView ivExplore;
    private ImageView ivCreate;

    public String title;
    public String tags;
    public String description;
    public String Latitude;
    public String Longitude;
    public float lat;
    public float lng;
    //public Double lat;
    //public Double lng;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_review);

        //SharedPreferences sharedPreferences  = getSharedPreferences("FunViews",MODE_PRIVATE);
        //String UserId = sharedPreferences.getString("UserId", null);
        //Log.i("UserId", UserId);

        etTitle = (EditText) findViewById(R.id.title);
        etTags = (EditText) findViewById(R.id.tags);
        etDescription = (EditText) findViewById(R.id.description);
        btnReview = (Button) findViewById(R.id.btnReview);

        textLatitude = (TextView) findViewById(R.id.textLatitude);
        textLongitude = (TextView) findViewById(R.id.textLongitude);
        locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
        provider = locationManager.NETWORK_PROVIDER;

        ivExplore = (ImageView) findViewById(R.id.explore);
        ivCreate = (ImageView) findViewById(R.id.review);

        ivExplore.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getBaseContext(), ExploreActivity.class));
            }
        });

        ivCreate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getBaseContext(), CreateReview.class));
            }
        });

        btnReview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if ((ActivityCompat.checkSelfPermission(getApplicationContext(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) && (ActivityCompat.checkSelfPermission(getApplicationContext(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED)) {

                    return;
                }
                Location location = locationManager.getLastKnownLocation(provider);
                if (location != null) {
                    Log.i("Location Info", "Location Achieved");
                     lat = (float) location.getLatitude();
                     lng = (float) location.getLongitude();
                } else {
                    Log.i("Location Info", "No Location");
                }
                title = etTitle.getText().toString();
                tags = etTags.getText().toString();
                description = etDescription.getText().toString();
                //Latitude = Double.toString(lat);
                //Longitude = Double.toString(lng);

                Log.i("Title", title);
                Log.i("Tags", tags);
                Log.i("Description", description);
                //Log.i("Latitude", Latitude);
                //Log.i("Longitude", Longitude);

                try {
                    sendData();
                } catch (ParseException e) {
                    e.printStackTrace();
                }
            }
        });

        /*if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            return;
        }

        Location location = locationManager.getLastKnownLocation(provider);
        if (location != null) {
            Log.i("Location Info", "Location achieved");
            Double lat = location.getLatitude();
            Double lng = location.getLongitude();

            Log.i("Latitude", lat.toString());
            Log.i("Longitude", lng.toString());
        } else {
            Log.i("Location Info", "No Location");
        }*/
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            return;
        }

        locationManager.requestLocationUpdates(provider, 400, 1, this);

    }

    protected void onPause() {
        super.onPause();

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            return;
        }
        locationManager.removeUpdates(this);
    }

    @Override
    public void onLocationChanged(Location location) {
        float lat = (float) location.getLatitude();
        float lng = (float) location.getLongitude();

        Log.i("Latitude", String.valueOf(lat));
        Log.i("Longitude", String.valueOf(lng));

    }

    @Override
    public void onStatusChanged(String provider, int status, Bundle extras) {

    }

    @Override
    public void onProviderEnabled(String provider) {

    }

    @Override
    public void onProviderDisabled(String provider) {

    }

    private void sendData() throws ParseException {

        String someDate = "1995-01-01";
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date date = sdf.parse(someDate);
        int user = 8;

        String URL = AppController.IP_ADDRESS+"ReviewsApi";
        int actualID = getSharedPreferences("FunViews",MODE_PRIVATE).getInt("UserId",-1);
        Review review =  new Review(1, title, tags, "Active", 0, 0, someDate, actualID, description, lng, lat);
        Gson gson = new Gson();
        String jsonString = gson.toJson(review);
        Log.i("JSONSTRING", jsonString);

        JSONObject jsonObject = null;
        try {
            jsonObject = new JSONObject(jsonString);
            Log.d("JSONfORMAT",jsonString);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        JsonObjectRequest objectRequest = new JsonObjectRequest(Request.Method.POST, URL,jsonObject, new Response.Listener<JSONObject>() {

            @Override
            public void onResponse(JSONObject response) {

                Log.i("respVolley:",response.toString());
                startActivity(new Intent(getBaseContext(),LoginActivity.class));

            }
        }, mError);
        //FOLLOWING LINE IS FOR SETTING TIMEOUT AND RETRY
        //50000 MEANS TIMEOUT WILL OCCUR AFTER 50 SECONDS
        objectRequest.setRetryPolicy(new DefaultRetryPolicy(50000,DefaultRetryPolicy.DEFAULT_MAX_RETRIES,DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
        AppController.getInstance().getRequestQueue().add(objectRequest);
    }

    private Response.ErrorListener mError = new Response.ErrorListener() {
        @Override
        public void onErrorResponse(VolleyError error) {

            Log.i("ERRORVOLLEY",error.toString());

        }
    };

    public void getLocation(View view) {
        provider = locationManager.NETWORK_PROVIDER;
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            return;
        }
        Location location = locationManager.getLastKnownLocation(provider);
        Double lat = location.getLatitude();
        Double lng = location.getLongitude();

        textLatitude.setText("Latitude: "+lat.toString());
        textLongitude.setText("Logitude: "+lng.toString());
    }
}
