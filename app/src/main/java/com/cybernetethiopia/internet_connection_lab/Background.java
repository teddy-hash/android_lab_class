package com.cybernetethiopia.internet_connection_lab;

import android.content.Context;
import android.os.AsyncTask;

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


public class Background extends AsyncTask<String,Void,String> {
    Context context;
//    ProgressDialog pdLoading = new ProgressDialog(getContext());
    private final MyCallback myCallback;
    Background(Context ctx, MyCallback myCallback)
    {
        context = ctx;
        this.myCallback = myCallback;
    }

    @Override
    protected String doInBackground(String... params) {
        String type = params[0];
        String changepassword_url = "http://10.141.65.6/changepassword_android.php";
        String forgot_url = "http://10.141.65.6/forgotpassword_android.php";
        String signup_url= "http://10.141.65.6/signupdata.php";
        if(type.equals("signup"))
        {
            try {
                String firstname= params[1];
                String middlename= params[2];
                String email= params[3];
                String password1= params[4];
                String cbeaccount= params[5];
                String phonenumber= params[6];
                String macaddress= params[7];
                URL url = new URL(signup_url);
                HttpURLConnection httpURLConnection = (HttpURLConnection)url.openConnection();
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(true);
                OutputStream outputStream = httpURLConnection.getOutputStream();
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
                String post_data = URLEncoder.encode("firstname","UTF-8")+"="+ URLEncoder.encode(firstname,"UTF-8")+"&"+
                        URLEncoder.encode("middlename","UTF-8")+"="+ URLEncoder.encode(middlename,"UTF-8")+"&"+
                        URLEncoder.encode("email","UTF-8")+"="+ URLEncoder.encode(email,"UTF-8")+"&"+
                        URLEncoder.encode("cbeaccount","UTF-8")+"="+ URLEncoder.encode(cbeaccount,"UTF-8")+"&"+
                        URLEncoder.encode("phonenumber","UTF-8")+"="+ URLEncoder.encode(phonenumber,"UTF-8")+"&"+
                        URLEncoder.encode("password","UTF-8")+"="+ URLEncoder.encode(password1,"UTF-8")+"&"+
                        URLEncoder.encode("macaddress","UTF-8")+"="+ URLEncoder.encode(macaddress,"UTF-8")+"&"+
                        URLEncoder.encode("appname","UTF-8")+"="+ URLEncoder.encode("cybernet_work","UTF-8");

                bufferedWriter.write(post_data);
                bufferedWriter.flush();
                bufferedWriter.close();
                outputStream.close();
                InputStream inputStream = httpURLConnection.getInputStream();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream,"UTF-8"));

                String result="";
                String line="";
                while((line = bufferedReader.readLine())!= null) {
                    result += line;
                }
                bufferedReader.close();
                inputStream.close();
                httpURLConnection.disconnect();
                return result.trim();
                //return sb.toString().trim();
            } catch (MalformedURLException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        else if(type.equals("forgotpassword"))
        {
            try {

                URL url = new URL(forgot_url);
                String email=params[1];
                HttpURLConnection httpURLConnection = (HttpURLConnection)url.openConnection();
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(true);
                OutputStream outputStream = httpURLConnection.getOutputStream();
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
                String post_data = URLEncoder.encode("email","UTF-8")+"="+ URLEncoder.encode(email,"UTF-8");
                bufferedWriter.write(post_data);
                bufferedWriter.flush();
                bufferedWriter.close();
                outputStream.close();
                InputStream inputStream = httpURLConnection.getInputStream();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream,"UTF-8"));

               // StringBuilder sb = new StringBuilder();
                String result="";
                String line="";
                while((line = bufferedReader.readLine())!= null) {
                    //sb.append( line+"\n");
                    result+=line;
                }
                bufferedReader.close();
                inputStream.close();
                httpURLConnection.disconnect();
                return result;
               // return sb.toString().trim();
            } catch (MalformedURLException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        else if(type.equals("changepassword"))
        {
            try {
                String oldpassword = params[1];
                String newpassword = params[2];
                String ownerid = params[3];

                URL url = new URL(changepassword_url );
                HttpURLConnection httpURLConnection = (HttpURLConnection)url.openConnection();
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(true);
                OutputStream outputStream = httpURLConnection.getOutputStream();
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
                String post_data = URLEncoder.encode("oldpassword","UTF-8")+"="+ URLEncoder.encode(oldpassword,"UTF-8")+"&"+
                        URLEncoder.encode("newpassword","UTF-8")+"="+ URLEncoder.encode(newpassword,"UTF-8")+"&"+
                        URLEncoder.encode("ownerid","UTF-8")+"="+ URLEncoder.encode(ownerid,"UTF-8");
                bufferedWriter.write(post_data);
                bufferedWriter.flush();
                bufferedWriter.close();
                outputStream.close();
                InputStream inputStream = httpURLConnection.getInputStream();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream,"UTF-8"));
                String result="";
                String result2="";
                String line="";
                while((line = bufferedReader.readLine())!= null) {
                    result += line;
                }
                bufferedReader.close();
                inputStream.close();
                httpURLConnection.disconnect();
                return result;
            } catch (MalformedURLException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return null;
    }
    @Override
    protected void onPreExecute() {
        super.onPreExecute();
       // pdLoading.setMessage("\tLoading...");
        //pdLoading.setCancelable(false);
        //pdLoading.show();
    }

    @Override
    protected void onPostExecute(String result) {
        super.onPostExecute(result);
        //pdLoading.dismiss();
        myCallback.onResult(result);
    }
    @Override
    protected void onProgressUpdate(Void... values)
    {
        super.onProgressUpdate(values);
    }
}