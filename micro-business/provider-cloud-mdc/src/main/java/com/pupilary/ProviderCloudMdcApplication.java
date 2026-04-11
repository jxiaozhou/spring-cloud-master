package com.pupilary;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * @author 蒋孝宙
 * @date 2023-3-30
 */
@EnableDiscoveryClient
@SpringBootApplication
public class ProviderCloudMdcApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProviderCloudMdcApplication.class, args);
    }

}
