package com.examen;

import com.examen.producers.CambiosProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class KafkaProducerApplication implements CommandLineRunner {
    @Autowired
    private CambiosProducer cambiosProducer;
    public static void main(String[] args) {
        SpringApplication.run(KafkaProducerApplication.class, args);
    }
    @Override
    public void run(String... args) throws Exception {
        System.out.println("Starting KafkaProducerApplication");
        cambiosProducer.enviarMensaje();
    }

}
