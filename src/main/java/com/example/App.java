package com.example;

import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sns.model.PublishRequest;
import software.amazon.awssdk.services.sns.model.PublishResponse;

public class App {
    public static void main(String[] args) {

        // 1. Set the region
        Region region = Region.AP_SOUTH_1; // change to your region
        SnsClient snsClient = SnsClient.builder().region(region).build();

        // 2. SNS Topic ARN
        String topicArn = "arn:aws:sns:<REGION>:<ACCOUNT_ID>:<SNS_TOPIC_NAME>";

        // 3. Message to publish
        String message = "New user signed up! UserID: 101";

        // 4. Create publish request
        PublishRequest request = PublishRequest.builder()
                .message(message)
                .topicArn(topicArn)
                .build();

        // 5. Publish message
        try {
            PublishResponse result = snsClient.publish(request);
            System.out.println("Message sent! Message ID: " + result.messageId());
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            snsClient.close();
        }
    }
}


