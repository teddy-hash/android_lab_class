package com.cybernetethiopia.internet_connection_lab;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Collections;
import java.util.List;


public class Signup extends AppCompatActivity {

    EditText firstname,middlename,etmail,etpassword,etpassword2,cbeaccount=null,phonenumber=null;
    Button btsignup;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.signup);
        firstname =(EditText)findViewById(R.id.firstname);
        middlename=(EditText)findViewById(R.id.middlename);
        etmail=(EditText)findViewById(R.id.etEmail);
        etpassword=(EditText)findViewById(R.id.etPassword);
        etpassword2=(EditText)findViewById(R.id.etPassword2);
        etmail = (EditText)findViewById(R.id.etEmail);
        cbeaccount = (EditText)findViewById(R.id.cbeaccount);
        phonenumber = (EditText)findViewById(R.id.phonenumber);
        btsignup = (Button)findViewById(R.id.btsignup);
        firstname.requestFocus();
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE);

        btsignup.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                String fname = firstname.getText().toString();
                String mname = middlename.getText().toString();
                String email = etmail.getText().toString();
                String macaddress= getMacAddress();
                String myphonenumber = phonenumber.getText().toString();
                String mycbeaccount=cbeaccount.getText().toString();
                String password1 = etpassword.getText().toString();
                String password2 = etpassword2.getText().toString();
               if(!(fname.isEmpty()&& mname.isEmpty()&& email.isEmpty()&& password1.isEmpty()&& password2.isEmpty()))
               {            Toast.makeText(getApplicationContext(), "Working on it!",
                       Toast.LENGTH_LONG).show();
                   new Background(getApplicationContext(), new MyCallback() {
                       @Override
                       public void onResult(String result) {

                           if(result.equals("Signup Success"))
                           {
                               Toast.makeText(getApplicationContext(), result,
                                       Toast.LENGTH_LONG).show();
                               Intent intent = new Intent(Signup.this,LoginActivity.class);
                               startActivity(intent);
                           }
                           else{
                            Toast.makeText(getApplicationContext(), result,
                                   Toast.LENGTH_LONG).show();}

                       }
                   }).execute("signup",fname,mname,email,password1,mycbeaccount,myphonenumber,macaddress);
               }
               else if(!password1.equals(password2))
               {
                   Toast.makeText(getApplicationContext(), "Your password do not match!",
                           Toast.LENGTH_LONG).show();
                   AlertDialog.Builder builder1 = new AlertDialog.Builder(Signup.this);
                   builder1.setMessage("Your password do not match!");
                   builder1.setCancelable(true);
               }
               else{
                   Toast.makeText(getApplicationContext(), "Please Fill all the fields!",
                           Toast.LENGTH_LONG).show();
               }
            }
        });
    }
    public String getMacAddress(){
        try{
            List<NetworkInterface> networkInterfaceList = Collections.list(NetworkInterface.getNetworkInterfaces());
            String stringMac = "";
            for(NetworkInterface networkInterface : networkInterfaceList)
            {
                if(networkInterface.getName().equalsIgnoreCase("wlon0"));
                {
                    for(int i = 0 ;i <networkInterface.getHardwareAddress().length; i++){
                        String stringMacByte = Integer.toHexString(networkInterface.getHardwareAddress()[i]& 0xFF);
                        if(stringMacByte.length() == 1)
                        {
                            stringMacByte = "0" +stringMacByte;
                        }
                        stringMac = stringMac + stringMacByte.toUpperCase()+"";
                    }
                    break;
                }
            }
            return stringMac;
        } catch (SocketException e) {
            e.printStackTrace();
        }
        return  "0";
    }

}