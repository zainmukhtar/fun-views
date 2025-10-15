package com.example.zain.funviews;

import android.content.Intent;
import android.content.SharedPreferences;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.google.gson.Gson;

import org.json.JSONObject;

import java.util.*;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LoginActivity extends AppCompatActivity {

    private TextView tvSignUp;
    private EditText etEmail;
    private EditText etPassword;
    private Button btnSignIn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        btnSignIn.setOnClickListener(new View.OnClickListener() {
            @Override

            tvSignUp = (TextView) findViewById(R.id.signup);
            etEmail = (EditText) findViewById(R.id.email);
            etPassword = (EditText) findViewById(R.id.password);
            btnSignIn = (Button) findViewById(R.id.btnSignIn);
            public void onClick(View v) {
                /*if(!validateEmail(etEmail.getText().toString())) {
                    etEmail.setError("Invaid Email");
                    etEmail.requestFocus();
                } else if(!validatePassword(etPassword.getText().toString())) {
                    etPassword.setError("Incorrect Password");
                    etPassword.requestFocus();
                } else {
                    Toast.makeText(getApplicationContext(),"Login Successful",Toast.LENGTH_LONG).show();
                }*/

                testForGet();
            }
        });

        tvSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getBaseContext(),SignUpActivity.class));
            }
        });
    }

    protected boolean validateEmail(String email) {
        String emailPattern = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
                + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";
        Pattern pattern = Pattern.compile(emailPattern);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    protected boolean validatePassword(String password) {
        if(password != null && password.equals("abcd1234")) {
            return true;
        } else {
            return false;
        }
    }

    /*protected boolean valEmail(String email) {
        if(email.equals("adeel@gmail.com")) {
            return false;
        } else {
            return true;
        }
    }*/


    private void testForGet()
    {
        String userName = etEmail.getText().toString();
        //String password = etPassword.getText().toString();
        String url = AppController.IP_ADDRESS+"LoginUsersApi/GetLogin/"+userName;
        StringRequest stringRequest = new StringRequest(Request.Method.GET, url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                Log.d("RESPONSEGET",response);
                Gson gson = new Gson();
                Test test = gson.fromJson(response,Test.class);
                //checks the password match or not
                SharedPreferences sharedPreferences  = getSharedPreferences("FunViews",MODE_PRIVATE);
                sharedPreferences.edit().putInt("UserId",test.getUserID()).commit();

                if(validateUser(test))
                {
                    startActivity(new Intent(getBaseContext(),CreateReview.class));
                }
                else
                {
                    etPassword.setError("Incorrect Username or Password");
                    etPassword.requestFocus();
                }
                Log.d("UserConvo",test.getUserPassword());
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.d("RESPONSEGET",error.toString());
                etEmail.setError("Incorrect Username");
                etEmail.requestFocus();
                etEmail.setText(null);
                Toast.makeText(getBaseContext(), "Try Again", Toast.LENGTH_LONG).show();
            }
        });

        stringRequest.setRetryPolicy(new DefaultRetryPolicy(50000,DefaultRetryPolicy.DEFAULT_MAX_RETRIES,DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
        AppController.getInstance().addToRequestQueue(stringRequest);
    }

    private boolean validateUser(Test test)
    {
        //Todo: do all the validations here
        String pass = etPassword.getText().toString();
        return (pass.equals(test.getUserPassword()));
    }
}
