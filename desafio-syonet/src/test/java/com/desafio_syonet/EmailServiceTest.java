package com.desafio_syonet;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.amazonaws.services.simpleemail.AmazonSimpleEmailService;
import com.amazonaws.services.simpleemail.model.SendEmailRequest;
import com.newsletter.config.EmailService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.Spy;
import org.springframework.test.util.ReflectionTestUtils;

class EmailServiceTest {

    @Spy
    private EmailService emailService;

    private AmazonSimpleEmailService mockSeS;

    @BeforeEach
    public void before() {
        MockitoAnnotations.openMocks(this);

        ReflectionTestUtils.setField(emailService, "accessKeyId", "fakeAccessKeyId");
        ReflectionTestUtils.setField(emailService, "secretAccessKey", "fakeSecretAccessKey");
        ReflectionTestUtils.setField(emailService, "mailFrom", "from@example.com");
        ReflectionTestUtils.setField(emailService, "regionName", "us-east-1"); 

        mockSeS = Mockito.mock(AmazonSimpleEmailService.class);
        Mockito.when(emailService.getClient()).thenReturn(mockSeS);
    }

    @Test
    void deveRetornarTrueQuandoNaoHaErro() {
        ArgumentCaptor<SendEmailRequest> captor = ArgumentCaptor.forClass(SendEmailRequest.class);

        boolean resultado = assertDoesNotThrow(
                () -> emailService.sendEmail("para@gmail.com", "teste", "corpo do email"));
        assertTrue(resultado);
        Mockito.verify(mockSeS).sendEmail(captor.capture());

        SendEmailRequest parametro = captor.getValue();
        assertEquals("para@gmail.com", parametro.getDestination().getToAddresses().get(0));
        assertEquals("teste", parametro.getMessage().getSubject().getData());
        assertEquals("corpo do email", parametro.getMessage().getBody().getHtml().getData());
    }

    @Test
    void deveRetornarFalseQuandoHaErro() {
        Mockito.when(mockSeS.sendEmail(Mockito.any()))
                .thenThrow(new RuntimeException("teste erro"));

        boolean resultado = assertDoesNotThrow(
                () -> emailService.sendEmail("para@gmail.com", "teste", "corpo do email"));
        assertFalse(resultado);
    }
}
