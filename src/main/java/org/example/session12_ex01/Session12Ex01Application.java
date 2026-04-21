package org.example.session12_ex01;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Slf4j
public class Session12Ex01Application {

    public static void main(String[] args) {
        SpringApplication.run(Session12Ex01Application.class, args);
        log.info("Hospital Web Service is ready on Embedded Tomcat!");
    }
}
