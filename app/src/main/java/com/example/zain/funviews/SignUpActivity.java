package com.example.zain.funviews;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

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
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SignUpActivity extends AppCompatActivity {

    private EditText etFullName;
    private EditText etUserName;
    private EditText etEmail;
    private EditText etPassword;
    private EditText etConfirmPassword;
    private TextView tvSignIn;
    private Button btnSignUp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);
        //etFullName = (EditText) findViewById(R.id.name);
        etUserName = (EditText) findViewById(R.id.username);
        etEmail = (EditText) findViewById(R.id.email);
        etPassword = (EditText) findViewById(R.id.password);
        etConfirmPassword = (EditText) findViewById(R.id.confirmPassword);
        tvSignIn = (TextView) findViewById(R.id.signin);
        btnSignUp = (Button) findViewById(R.id.button);

        btnSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(!valEmail(etEmail.getText().toString())) {
                    etEmail.setError("Email Already Exist. Please Sign In or Sign Up With Other Email");
                    etEmail.requestFocus();
                } else if (!validateNam(etUserName.getText().toString().trim())) {
                    etUserName.setError("Enter Username");
                    etUserName.requestFocus();
                } else if (!validateName(etUserName.getText().toString())) {
                    etUserName.setError("Only Alphabets & Numbers Are Allowed");
                    etUserName.requestFocus();
                } else if(!validateEmail(etEmail.getText().toString())) {
                    etEmail.setError("Invalid Email");
                    etEmail.requestFocus();
                } else if(!validatePassword(etPassword.getText().toString())) {
                    etPassword.setError("Password must be at least 8 characters");
                    etPassword.requestFocus();
                } else if(!isPasswordMatching(etPassword.getText().toString(),etConfirmPassword.getText().toString())) {
                    etConfirmPassword.setError("Password Mismatch");
                    etConfirmPassword.requestFocus();
                } else {
                    try {
                        sendData();
                    } catch (ParseException e) {
                        e.printStackTrace();
                    }

                }
            }
        });

        tvSignIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getBaseContext(), LoginActivity.class));
            }
        });


    }


    protected boolean validateNam(String name) {
        if(!name.isEmpty()) {
            return true;
        } else {
            return false;
        }
    }

    protected boolean validateName(String name) {
        String namePattern = "^[a-z0-9_-]{3,15}$";
        Pattern pattern = Pattern.compile(namePattern);
        Matcher matcher = pattern.matcher(name);
        return matcher.matches();
    }

    protected boolean validateEmail(String email) {
        String emailPattern = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
                + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";
        Pattern pattern = Pattern.compile(emailPattern);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    protected boolean validatePassword(String password) {
        if(password != null && password.length() > 7) {
            return true;
        } else {
            return false;
        }
    }

    protected boolean isPasswordMatching(String password, String confirmPassword) {
        Pattern pattern = Pattern.compile(password, Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(confirmPassword);

        if (!matcher.matches()) {
            return false;
        }
        return true;
    }

    protected boolean valEmail(String email) {
        if(email.equals("zain@gmail.com")) {
            return false;
        } else {
            return true;
        }
    }

    private void sendData() throws ParseException {
        //Toast.makeText(getApplicationContext(),"I am working",Toast.LENGTH_LONG).show();
        int id= 25;
        //String userName = String.valueOf(etName);
        //String userEmail = String.valueOf(etEmail);
        //String userPassword = String.valueOf(etPassword);
        String picPath = "dummyPath/to/Pic";
        //Log.i("UserName:",userName);
        //String fullName = (etFullName.getText().toString());
        String userName = (etUserName.getText().toString());
        String userEmail = (etEmail.getText().toString());
        String userPassword = (etPassword.getText().toString());
        String someDate = "1995-01-01";
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date date = sdf.parse(someDate);

        String URL = AppController.IP_ADDRESS+"UsersApi";

        //UserTemp temp = new UserTemp(0,userName,userEmail,"folder/66",new LoginUser(0,0,userEmail,userPassword,"Active",date));
        UserTemp temp = new UserTemp(0,userName,userEmail,"folder/66",new LoginUser(0,0,userName,userPassword,"Active",someDate));
        Gson gson = new Gson();
        final String jsonString = gson.toJson(temp);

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
                Gson gson = new Gson();
                /*try {
                    String tempDate =response.getJSONArray("LoginUsers").getJSONObject(0).getString("CreatedOn");
                    Log.i("Error Test", response.getJSONArray("LoginUsers").getJSONObject(0).getString("CreatedOn"));
                } catch (JSONException e) {
                    e.printStackTrace();
                }*/
                UserTemp userTemp = gson.fromJson(response.toString(),UserTemp.class);
                int id = userTemp.getId();
                if(id == -1)
                {
                    etEmail.setError("Email Already Registered");
                    etEmail.requestFocus();
                } else if(id == -2) {
                    etUserName.setError("Username Already Taken");
                    etUserName.requestFocus();
                }`
                else
                {
                    Toast.makeText(getApplicationContext(),"Sign Up Successful",Toast.LENGTH_LONG).show();
                    startActivity(new Intent(getBaseContext(), LoginActivity.class));
                }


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
}
