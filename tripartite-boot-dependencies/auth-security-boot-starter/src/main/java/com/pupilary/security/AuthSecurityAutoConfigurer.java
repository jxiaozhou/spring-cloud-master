package com.pupilary.security;

import com.pupilary.security.properties.WhiteProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

/**
 * @author takesi
 */
@EnableConfigurationProperties(WhiteProperties.class)
public class AuthSecurityAutoConfigurer implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(AuthSecurityAutoConfigurer.class);

    @Override
    public void run(String... args) throws Exception {
        logger.info("AuthSecurityAutoConfigurer is running...");
    }

}
