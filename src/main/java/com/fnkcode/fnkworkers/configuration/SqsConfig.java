package com.fnkcode.fnkworkers.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.sqs.SqsClient;

@Configuration
public class SqsConfig {

    @Bean
    public SqsClient sqsClient() {
        return SqsClient.builder()
                .region(Region.EU_WEST_1)
                .build();
    }

//    @EventListener(ApplicationReadyEvent.class)
//    public void testConnection() {
//        try {
//            SqsClient client = sqsClient();
//
//            System.out.println("--- SQS CONNECTION TEST START ---");
//            client.listQueues().queueUrls().forEach(url -> System.out.println("Found Queue: " + url));
//            System.out.println("--- SQS CONNECTION TEST SUCCESS ---");
//        } catch (Exception e) {
//            System.err.println("--- SQS CONNECTION TEST FAILED: " + e.getMessage());
//        }
//    }
}
