package io.batch.crono;


import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;


@Component
public class PingTask {
    private final String url = "https://radio-api-backend-latest.onrender.com/v1/countries?page=0&size=10";

    @Scheduled(fixedDelayString = "${app.ping.delay:60000}")
    public void ping() {
        System.out.println("Connecting to " + url + " at " + java.time.Instant.now());
        try {
            URL u = new URL(url);
            HttpURLConnection conn = (HttpURLConnection) u.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(10_000);
            conn.setReadTimeout(10_000);
            conn.connect();
            int status = conn.getResponseCode();
            System.out.println("Status: " + status);
            conn.disconnect();
        } catch (IOException e) {
            System.err.println("Error connecting to " + url + " -> " + e.getMessage());
        }
    }

}
