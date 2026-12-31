package com.ukbuild.aihub;

import org.json.*;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

final class LocalChat {
    static JSONObject call(String host, String path, JSONObject payload) throws Exception {
        if (!host.matches("[a-z0-9-]+[.][a-z0-9-]+[.]ts[.]net")) throw new IOException();
        HttpURLConnection conn=(HttpURLConnection)new URL("https://"+host+":8443/aihub/"+path).openConnection();
        try {
            conn.setInstanceFollowRedirects(false);
            conn.setConnectTimeout(10000);
            conn.setReadTimeout(path.equals("models")?15000:510000);
            conn.setDoOutput(true);
            conn.setRequestMethod("POST");
            conn.setRequestProperty("X-AIHub","1");
            conn.setRequestProperty("Content-Type","application/json");
            byte[] body=payload.toString().getBytes(StandardCharsets.UTF_8);
            conn.setFixedLengthStreamingMode(body.length);
            try(OutputStream out=conn.getOutputStream()){out.write(body);}
            if(conn.getResponseCode()!=200)throw new IOException();
            ByteArrayOutputStream buffer=new ByteArrayOutputStream();
            try(InputStream in=conn.getInputStream()){
                byte[] b=new byte[8192];int n;
                while((n=in.read(b))!=-1){
                    if(buffer.size()+n>512000)throw new IOException();
                    buffer.write(b,0,n);
                }
            }
            return new JSONObject(buffer.toString("UTF-8"));
        } finally {conn.disconnect();}
    }
}
