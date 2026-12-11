package com.cybernetethiopia.internet_connection_lab;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.List;


public class LoginActivity extends AppCompatActivity {
    final String TAG = "LoginActivity";
    String myresult="";
    EditText etEmail, etPassword;
    Button btnLogin;
    TextView tvRegister;
    TextView forgotpassword;
    AlertDialog.Builder builder;
    // JSON Node names
    private static final String TAG_SUCCESS = "success";
    private static final String TAG_PROFILE = "profile";
    private Session session;
    ProgressDialog progressDialog;
   // ArrayList<HashMap<String, String>> profilelist;
    @RequiresApi(api = Build.VERSION_CODES.P)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        builder = new AlertDialog.Builder(LoginActivity.this);
        progressDialog = new ProgressDialog(this);
        //getVpnconnection();
        progressDialog.setMessage("Loading...");
        progressDialog.setCancelable(true);
        etEmail = (EditText)findViewById(R.id.etEmail);
        etPassword = (EditText)findViewById(R.id.etPassword);
        btnLogin = (Button)findViewById(R.id.btnLogin);

        SharedPreferences sp1=this.getSharedPreferences("Login", MODE_PRIVATE);
        String unm=sp1.getString("username", null);
        String pass = sp1.getString("password", null);
        etEmail.setText(unm);
        etEmail.requestFocus();
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE);
        etPassword.setText(pass);
        tvRegister = (TextView)findViewById(R.id.tvRegister);
        forgotpassword= (TextView)findViewById(R.id.forgotpassword);
        session = new Session(LoginActivity.this);
            tvRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent4 = new Intent(LoginActivity.this,Signup.class);
                startActivity(intent4);
            }
        });
  forgotpassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent4 = new Intent(LoginActivity.this,Forgotpassword.class);
                startActivity(intent4);
            }
        });  /**/
        btnLogin.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
               // internetIsConnected();
                if(emptyValidate(etEmail,etPassword))
                {
                    Toast.makeText(getApplicationContext(),"Fill empty fields!",Toast.LENGTH_LONG).show();

                }
                else {
                    String username = etEmail.getText().toString();
                    password = etPassword.getText().toString();
                    doBackgroundTask(username, password);
                }
                progressDialog.show();
            }
        });

    }

    private boolean emptyValidate(EditText etEmail, EditText etPassword){
        String email = etEmail.getText().toString();
        String password = etPassword.getText().toString();
        return (email.isEmpty() && password.isEmpty());
    }
    String password = "";

    @Override
    protected void onResume() {
        super.onResume();
        // register connection status listener
       // MyApplication.getInstance().setConnectivityListener(this);
    }

    private void doBackgroundTask(String username,String password)
    {

        new Thread(new Runnable()
        {     List<JsonModel> jsonModelList = null;
             String result="";
            @Override
            public void run() {
                //do in background
               // String type = params[0];

                String login_url = "https://10.141.65.6/getlogin.php";
                try {
                    //String name = "hello";
                    URL url = new URL(login_url);
                    HttpURLConnection httpURLConnection = (HttpURLConnection)url.openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setDoInput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
                    String post_data = URLEncoder.encode("username","UTF-8")+"="+ URLEncoder.encode(username,"UTF-8")+"&"
                            + URLEncoder.encode("password","UTF-8")+"="+ URLEncoder.encode(password,"UTF-8");
                    bufferedWriter.write(post_data);
                    bufferedWriter.flush();
                    bufferedWriter.close();
                    outputStream.close();
                    InputStream inputStream = httpURLConnection.getInputStream();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream,"UTF-8"));

                    StringBuilder sb = new StringBuilder();

                    String result2="";
                    String line="";
                    while((line = bufferedReader.readLine())!= null) {
                        sb.append( line+"\n");
                    }
                    bufferedReader.close();
                    inputStream.close();
                    httpURLConnection.disconnect();
                    //return result;
                    result=sb.toString().trim();


                } catch (MalformedURLException e) {
                    e.printStackTrace();
                } catch (IOException e) {
                    e.printStackTrace();
                   // pdLoading.setMessage(e.getMessage());
                }
                runOnUiThread(new Runnable()
                {
                    //on post execute
                    @Override
                    public void run() {
                       progressDialog.dismiss();
                        String myresult2="",name="",role="",email=null,fname="",mname="";
                        String ownerid=null;
                        try {
                            JSONArray jsonArray = new JSONArray(result);
                            for (int i = 0; i < jsonArray.length(); i++) {
                                JSONObject obj = jsonArray.getJSONObject(i);
                                myresult2 = obj.getString("success");
                                name=obj.getString("username");
                                role=obj.getString("role");
                                fname=obj.getString("fname");
                                mname=obj.getString("mname");
                                //profileimage=obj.getString("profileimage");
                                email=obj.getString("email");
                                ownerid=obj.getString("id");
                                Toast.makeText(getApplicationContext(),email,Toast.LENGTH_LONG).show();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                        if(myresult2.trim().compareTo("true")==0)
                        {
                            String loginemail=etEmail.getText().toString();
                            String loginpassword=etPassword.getText().toString();
                            SharedPreferences sp=getSharedPreferences("Login", MODE_PRIVATE);
                            SharedPreferences.Editor Ed=sp.edit();
                            Ed.putString("username",loginemail );
                            Ed.putString("firstname",fname );
                            Ed.putString("middlename",mname );
                            Ed.putString("password",loginpassword);
                            Ed.putString("ownerid",ownerid);
                            Ed.commit();
                            Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                            intent.putExtra("username",name);
                            intent.putExtra("role",role);
                            intent.putExtra("firstname",fname);
                            intent.putExtra("middlename",mname);
                            intent.putExtra("email",email);
                            intent.putExtra("ownerid",ownerid);
                           // doBackground_vpn_connection(intent);
                            //session.setid(ownerid);
                        }
                        else{
                            tvRegister.setText("Incorrect Username or Password!");
                        }

                    }
                });
            }
        }).start();
    }


}