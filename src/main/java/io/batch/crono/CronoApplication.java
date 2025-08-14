package io.batch.crono;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class CronoApplication {
    public static void main(String[] args) {
        SpringApplication.run(CronoApplication.class, args);
    }
}
