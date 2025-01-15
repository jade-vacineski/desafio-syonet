/* package com.newsletter.infra.email;

import com.amazonaws.services.simpleemail.AmazonSimpleEmailService;
import com.amazonaws.services.simpleemail.AmazonSimpleEmailServiceClientBuilder;
import com.amazonaws.services.simpleemail.model.Body;
import com.amazonaws.services.simpleemail.model.Content;
import com.amazonaws.services.simpleemail.model.Destination;
import com.amazonaws.services.simpleemail.model.Message;
import com.amazonaws.services.simpleemail.model.SendEmailRequest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class EmailService {

    @Value("${mail.from}")
    private String mailFrom;

    @Value("${mail.region.name}")
    private String regionName;

    public boolean sendEmail(String to, String subject, String body) {

        try {
            AmazonSimpleEmailService client = getClient();
            SendEmailRequest request = new SendEmailRequest()
                    .withDestination(new Destination().withToAddresses(to))
                    .withMessage(new Message()
                            .withBody(new Body()
                                    .withText(new Content().withCharset("UTF-8").withData(body)))
                            .withSubject(new Content().withCharset("UTF-8").withData(subject)))
                    .withSource(mailFrom);
            client.sendEmail(request);
        } catch (Exception e) {
            log.error("ERRO AO ENVIAR EMAIL", e);
            return false;
        }

        return true;
    }

    AmazonSimpleEmailService getClient() {

        return AmazonSimpleEmailServiceClientBuilder.standard()
                .withRegion(regionName).build();
    }
}


 */
