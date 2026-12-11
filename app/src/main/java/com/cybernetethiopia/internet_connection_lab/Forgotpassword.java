package com.cybernetethiopia.internet_connection_lab;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class Forgotpassword extends AppCompatActivity {
    EditText etEmail;
    Button btnforgot;
    TextView tvforgot;
    ArrayList<String> resetpassword;
    ProgressDialog pdLoading ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgotpassword);
        etEmail=(EditText)findViewById(R.id.edEmail);
        etEmail.requestFocus();
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE);
        btnforgot=(Button)findViewById(R.id.btnforgot);
        tvforgot=(TextView)findViewById(R.id.tvforgot);
        getSupportActionBar().setDisplayShowHomeEnabled(true);
        pdLoading = new ProgressDialog(Forgotpassword.this);
        btnforgot.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                String email = etEmail.getText().toString();
                if(email.isEmpty())
                {
                    tvforgot.setText("Please enter your email!");
                }else{
                //  backgroundWorker
                    pdLoading.setMessage("\tLoading...");
                    pdLoading.setCancelable(false);
                    pdLoading.show();
                    new Background(getApplicationContext(), new MyCallback() {
                        @Override
                        public void onResult(String result) {
                            pdLoading.dismiss();
                            Toast.makeText(Forgotpassword.this, result, Toast.LENGTH_LONG).show();
                            resetpassword= new ArrayList<String>();
                            tvforgot.setText(result);

                        }
                    }).execute("forgotpassword",email);

                }
            }});

    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    /*private boolean emptyValidate(EditText etEmail){
        String email = etEmail.getText().toString();
        return (email.isEmpty() && password.isEmpty());
    }*/
}
