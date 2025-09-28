package com.examen.clients;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class EarthQuakeClient {
    private final WebClient  webClient;
    private final Logger logger = LoggerFactory.getLogger(EarthQuakeClient.class);
    public EarthQuakeClient() {
        this.webClient = WebClient.create("https://earthquake.usgs.gov/earthquakes/feed/v1.0/summary/all_hour.geojson");

    }
    public String getData(){
        try {
            return webClient.get()
                    .retrieve()
                    .bodyToMono(String.class).block();

        } catch (Exception ex) {
            logger.error(ex.getMessage());
        }
        return null;
    }

}
