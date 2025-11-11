package org.avol.jdk21.httpclient;

import java.net.http.HttpClient;

public class HttpClientEx {

    public static void main(String[] args) {
        try (HttpClient httpClient = HttpClient.newBuilder()
                .build()) {   //httpclient is auto closable now.
            //Your code here.
            httpClient.isTerminated();
        } catch (Exception e) {
            e.printStackTrace();
        }


    }
}
