package com.testingautomation.testingautomationplatform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class TestingAutomationPlatformApplication {

    public static void main(String[] args) {
        SpringApplication.run(TestingAutomationPlatformApplication.class, args);
    }

}
