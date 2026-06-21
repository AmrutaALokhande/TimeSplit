package com.assign;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class firebaseAuth {

    // private static final String AP_KEY="AIzaSyC5j89SU0G0ED35dQWNdEruafFUtdiygYg";
    // public boolean signInWithMailAndPassword(String email, String password){
    //     try{
    //         URL url=new URL("https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key="+AP_KEY);
    //         HttpURLConnection conn=(HttpURLConnection)url.openConnection();
    //         conn.setRequestMethod("POST");
    //         conn.setRequestProperty("Content-Type", "application/json");
    //         conn.setDoOutput(true);
    //         String payload=String.format(
    //              "{\\\"email\\\":\\\"%s\\\",\\\"password\\\":\\\"%s\\\",\\\"returnSecureToken\\\":true}",email,password
    //         );
    //         OutputStream os=null;
    //         os=conn.getOutputStream();
    //         os.write(payload.getBytes());
    //         int responseCode=conn.getResponseCode();
    //         if(responseCode==200){
    //             //login successful
    //             return true;
    //         }else{
    //             //login fail
    //             try(BufferedReader br=new BufferedReader(new InputStreamReader(conn.getErrorStream()))){
    //                 String line;
    //                 while((line=br.readLine())!=null){
    //                     System.out.println(line);
    //                 }
    //             }
    //             return false;
    //         }



    //     }catch(Exception ex){
    //         ex.printStackTrace();
    //         return false;
    //     }
    // }
    
}
