package com.pipilary;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * @author takesi
 */
@EnableEurekaServer
@SpringBootApplication
public class EurekaCloudStarterApplication {

    public static void main(String[] args) {
        SpringApplication.run(EurekaCloudStarterApplication.class, args);
    }
}
