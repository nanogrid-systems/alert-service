package com.nanogrid.alert.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class DataprocessorClient {

    private final WebClient client = WebClient.create("http://data-processor:8080");

    public String fetchDataprocessor(String id) {
        return client.get()
                .uri("/v2/dataprocessor/" + id)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
