package com.examen.consumers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {
    private static final Logger log = LoggerFactory.getLogger(KafkaConsumer.class);
    @KafkaListener(groupId = "miGrupo",topics = "topic")
    public void consumir(String mensaje){
        log.info("Mensaje recibido"+mensaje);


    }
}
