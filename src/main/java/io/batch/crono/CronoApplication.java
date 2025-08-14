package io.batch.crono;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

@SpringBootApplication
public class CronoApplication implements CommandLineRunner {

    private int period = 60000;
    private String url = "https://radio-api-backend-latest.onrender.com/v1/countries?page=0&size=10";

    public static void main(String[] args) {
        SpringApplication.run(CronoApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        while (true) {
            try {
                Thread.sleep(period);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("Connecting to "+url);

            try {
                URL url = new URL(this.url);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");
                conn.connect();
                int status = conn.getResponseCode();
                System.out.println("Status: " + status);
                conn.disconnect();

            } catch (IOException e) {
                System.err.println("Error connecting to https://www.google.com");
            }
        }

    }
}
