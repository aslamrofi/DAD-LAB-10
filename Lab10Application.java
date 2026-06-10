package org.springdemo.lab10;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// We can remove the security exclusions because your custom SpringSecurity.java
// automatically overrides the default Spring Boot security settings.
@SpringBootApplication
public class Lab10Application {

    public static void main(String[] args) {
        SpringApplication.run(Lab10Application.class, args);
    }

}
