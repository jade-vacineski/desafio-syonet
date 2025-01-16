package com.newsletter.config;

import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.simpleemail.AmazonSimpleEmailService;
import com.amazonaws.services.simpleemail.AmazonSimpleEmailServiceClientBuilder;
import com.amazonaws.services.simpleemail.model.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class EmailService {

    @Value("${mail.from}")
    private String mailFrom;

    @Value("${mail.region.name}")
    private String regionName;

    @Value("${aws.access-key-id}")
    private String accessKeyId;

    @Value("${aws.secret-access-key}")
    private String secretAccessKey;

    public boolean sendEmail(String to, String subject, String body) {
        try {
            AmazonSimpleEmailService client = getClient();
            SendEmailRequest request = new SendEmailRequest()
                    .withDestination(new Destination().withToAddresses(to))
                    .withMessage(new Message()
                            .withBody(new Body()
                                    .withHtml(new Content().withCharset("UTF-8").withData(body))) 
                            .withSubject(new Content().withCharset("UTF-8").withData(subject)))
                    .withSource(mailFrom);
            client.sendEmail(request);
            return true;
        } catch (Exception e) {
            log.error("ERRO AO ENVIAR EMAIL", e);
            return false;
        }
    }

    private AmazonSimpleEmailService getClient() {
        BasicAWSCredentials awsCreds = new BasicAWSCredentials(accessKeyId, secretAccessKey);
        return AmazonSimpleEmailServiceClientBuilder.standard()
                .withRegion(Regions.fromName(regionName))
                .withCredentials(new AWSStaticCredentialsProvider(awsCreds))
                .build();
    }
}
