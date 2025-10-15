package com.example.zain.funviews;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Criteria;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.support.v4.app.ActivityCompat;
import android.support.v4.app.FragmentActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.gson.Gson;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;


public class ExploreActivity extends FragmentActivity implements LocationListener, GoogleMap.OnMarkerClickListener {

    private GoogleMap mMap;
    LocationManager locationManager;
    String provider;
    //public Marker myMarker[] = null;
    //private ArrayList<Marker> mMarkerArray = new ArrayList<Marker>();
    private HashMap<Marker, Integer> mHashMap = new HashMap<Marker, Integer>();
    //private ArrayList<String> myList = new ArrayList<String>();
    //public Marker[] markers= new Marker[1];
    public Marker marker;
    public Marker userLocation;
    public int i;

    private ImageView ivExplore;
    private ImageView ivCreate;


    private static String date;//changed to string
    static Review review = new Review(8, "Through Object", "Test Tags", "Active", 9, 3, date, 8, "This is test description", 0, 0);


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explore);
        setUpMapIfNeeded();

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

        locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
        provider = locationManager.NETWORK_PROVIDER;



        testForGet();
    }

    @Override
    protected void onResume() {
        super.onResume();
        setUpMapIfNeeded();
        mMap.setOnMarkerClickListener(this);

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            return;
        }
        locationManager.requestLocationUpdates(provider, 400, 1, this);
    }

    private void setUpMapIfNeeded() {
        if (mMap == null) {
            mMap = ((SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map))
                    .getMap();
            if (mMap != null) {
                setUpMap();
            }
        }
    }

    private void setUpMap() {

    }

    private void showReviewsOMap(ReviewTemp[] reviewTemps)
    {
        int arrayLength=reviewTemps.length;
        mMap.clear();
        for(int i = 0; i < arrayLength; ++i)
        {

//            Review[] reviews = reviewTemps[i].getUser().getReviews();


            marker = mMap.addMarker(new MarkerOptions().position(new LatLng(reviewTemps[i].getLatitude(), reviewTemps[i].getLongitude())).title(reviewTemps[i].getReviewTitle()).snippet(String.valueOf(reviewTemps[i].getReviewID())));
            //marker = mMap.addMarker(new MarkerOptions().position(new LatLng(31.573014, 74.3913304)).title("Your Location").snippet("Map Marker 3"));
            mHashMap.put(marker, i);

            /*int len = reviews.length;
            for(i=1; i<len;i++) {

                marker = mMap.addMarker(new MarkerOptions().position(new LatLng(reviews[i].getLatitude(), reviews[i].getLongitude())).title(reviews[i].getReviewTitle()).snippet(String.valueOf(reviews[i].getReviewID())));
                //marker = mMap.addMarker(new MarkerOptions().position(new LatLng(31.573014, 74.3913304)).title("Your Location").snippet("Map Marker 3"));
                mHashMap.put(marker, i);
            }*/
        }
    }

    private void testForGet()
    {
        String url = AppController.IP_ADDRESS+"ReviewsApi";
        StringRequest stringRequest = new StringRequest(Request.Method.GET, url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                Log.d("COLLECTION",response);
                Gson gson = new Gson();
                ReviewTemp[] reviewTemps = gson.fromJson(response,ReviewTemp[].class);
                showReviewsOMap(reviewTemps);

                /*DO NOT USE ZERO 0 INDEX FOR REVIEW ARRAY*/
                /*Log.i("conversion", Integer.toString(reviewTemps[0].getUser().getReviews()[1].getReviewDislikes()));

                mMap.clear();

                Review[] reviews = reviewTemps[0].getUser().getReviews();



                int len = reviews.length;
                for(i=1; i<len;i++) {

                    marker = mMap.addMarker(new MarkerOptions().position(new LatLng(reviews[i].getLatitude(), reviews[i].getLongitude())).title(reviews[i].getReviewTitle()).snippet(String.valueOf(reviews[i].getReviewID())));
                    //marker = mMap.addMarker(new MarkerOptions().position(new LatLng(31.573014, 74.3913304)).title("Your Location").snippet("Map Marker 3"));
                    mHashMap.put(marker, i);
                }
*/
               /* marker = mMap.addMarker(new MarkerOptions().position(new LatLng(31.573014, 74.3913304)).title("Your Location2").snippet("Map Marker 3"));
                mHashMap.put(marker, 1);

                marker = mMap.addMarker(new MarkerOptions().position(new LatLng(31.5735268, 74.4075628)).title("Your Location3").snippet("Map Marker 3"));
                mHashMap.put(marker, 2);*/
                //marker = mMap.addMarker(new MarkerOptions().position(new LatLng(31.573014, 74.3913304)).title("Your Location").snippet("Map Marker 3"));

                Log.i("Value of i", String.valueOf(i));



                /*for(int i=0; i<reviewTemps.length;i++)
                {
                    Log.i("Value of i", String.valueOf(i));
                }*/

//                Log.d("GSONFORMAT", gson.toString());
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.d("RESPONSEGET",error.toString());
                Toast.makeText(getBaseContext(), "Try Again", Toast.LENGTH_LONG).show();
            }
        });

        stringRequest.setRetryPolicy(new DefaultRetryPolicy(50000,DefaultRetryPolicy.DEFAULT_MAX_RETRIES,DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
        AppController.getInstance().addToRequestQueue(stringRequest);
    }

    @Override
    public void onLocationChanged(Location location) {
        Double lat = location.getLatitude();
        Double lng = location.getLongitude();

        Geocoder geocoder = new Geocoder(getApplicationContext(), Locale.getDefault());

        List<Address> listAddresses = null;
        try {
            listAddresses = geocoder.getFromLocation(lat, lng, 1);

            if(listAddresses != null && listAddresses.size() > 0) {
                Log.i("PlaceInfo", listAddresses.get(0).toString());
                String address = "";
                for(int i=0; i <= listAddresses.get(0).getMaxAddressLineIndex(); i++) {
                    address = listAddresses.get(0).getAddressLine(1);
                }

            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        Log.i("Latitude", lat.toString());
        Log.i("Longitude", lng.toString());


        LatLng latLng = new LatLng(lat,lng);
        if(userLocation == null)
        {

            userLocation = mMap.addMarker(new MarkerOptions().position(latLng).title("Your Location"));
        }
        else
        {
            userLocation.setPosition(latLng);
        }
        //myMarker.getSnippet();
        //String snip = myMarker.getSnippet();
        //myMarker.showInfoWindow();
//        mMap.addMarker(new MarkerOptions().position(latLng).title("Your Location"));
        mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(lat, lng), 15));

        //mMap.addMarker(new MarkerOptions().position(new LatLng(31.5702892, 74.3929569)).title("Your Location").snippet("Map Marker 2"));

        //mMap.addMarker(new MarkerOptions().position(new LatLng(31.573014, 74.3913304)).title("Your Location").snippet("Map Marker 3"));
        //mMap.addMarker(new MarkerOptions().position(new LatLng(31.5871656, 74.3834807)).title("Your Location").snippet("Map Marker 4"));
        //mMap.addMarker(new MarkerOptions().position(new LatLng(31.5735268, 74.4075628)).title("Your Location").snippet("Map Marker 5"));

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

    @Override
    protected void onPause() {
        super.onPause();

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            return;
        }
        locationManager.removeUpdates(this);
    }

    @Override
    public boolean onMarkerClick(Marker marker) {

        if(marker.getTitle().equals("Your Location"))
        {
            Toast.makeText(getApplicationContext(),"Your Location", Toast.LENGTH_LONG).show();
            return false;
        } else {

            int pos = mHashMap.get(marker);
            Log.i("Position of arraylist", pos + "");
            String msg = marker.getTitle() + marker.getPosition().latitude + marker.getPosition().longitude;
            Toast.makeText(getApplicationContext(), msg, Toast.LENGTH_LONG).show();
            String markerID = marker.getSnippet();
            Log.i("Snippet", marker.getSnippet());
            //startActivity(new Intent(getBaseContext(), CreateReview.class));

            String url = AppController.IP_ADDRESS + "ReviewsApi/" + String.valueOf(markerID);
            StringRequest stringRequest = new StringRequest(Request.Method.GET, url, new Response.Listener<String>() {
                @Override
                public void onResponse(String response) {

                    Log.d("obj", response);
                    Gson gson = new Gson();
                    ReviewTemp objReviewTemps = gson.fromJson(response, ReviewTemp.class);
                    Log.i("objdes", objReviewTemps.getReviewDescription());

                    Intent intent = new Intent(getApplicationContext(), ReviewDetail.class);
                    intent.putExtra("ReviewTitle", objReviewTemps.getReviewTitle());
                    intent.putExtra("ReviewTags", objReviewTemps.getReviewTags());
                    intent.putExtra("ReviewDescription", objReviewTemps.getReviewDescription());
                    startActivity(intent);

                    Log.d("GSONFORMAT", gson.toString());
                }
            }, new Response.ErrorListener() {
                @Override
                public void onErrorResponse(VolleyError error) {
                    Log.d("RESPONSEGET", error.toString());
                    Toast.makeText(getBaseContext(), "Try Again", Toast.LENGTH_LONG).show();
                }
            });

            stringRequest.setRetryPolicy(new DefaultRetryPolicy(50000, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
            AppController.getInstance().addToRequestQueue(stringRequest);

        }

        //marker.getId();

        /*if(marker.equals()) {
            //myMarker.hideInfoWindow();
            String msg = marker.getTitle() +marker.getPosition().latitude +marker.getPosition().longitude;
            Toast.makeText(getApplicationContext(),msg, Toast.LENGTH_LONG).show();
            startActivity(new Intent(getBaseContext(), CreateReview.class));
        }*/

        return false;
    }
}
