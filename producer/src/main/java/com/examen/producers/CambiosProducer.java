package com.examen.producers;

import com.examen.clients.EarthQuakeClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

import java.net.URI;

@Service
public class CambiosProducer {
    private static final Logger logger = LoggerFactory.getLogger(CambiosProducer.class);
    private KafkaTemplate<String, String> kafkaTemplate;
    private EarthQuakeClient earthQuakeClient;
    public CambiosProducer(KafkaTemplate<String, String> kafkaTemplate, EarthQuakeClient earthQuakeClient) {
        this.kafkaTemplate = kafkaTemplate;
        this.earthQuakeClient = earthQuakeClient;
    }
    public void enviarMensaje()  {
        try {
            logger.info("Enviando mensaje");
            var datos = this.earthQuakeClient.getData();
            logger.info("Datos enviados"+ datos);
            Message<String> message = MessageBuilder
                    .withPayload(datos)
                    .setHeader(KafkaHeaders.TOPIC, "topic")
                    .build();
            kafkaTemplate.send(message);
            logger.info("Mensaje enviado");

        } catch (Exception e) {
            System.out.println("e = " + e);
        }





    }
}
