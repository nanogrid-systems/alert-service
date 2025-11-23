package com.nanogrid.alert.controller;

import org.springframework.web.bind.annotation.*;
import com.nanogrid.alert.client.DataprocessorClient;
@RestController
@RequestMapping("/alert")
public class AlertController {
    private final DataprocessorClient dataprocessorClient;
    public AlertController(DataprocessorClient dataprocessorClient) {
        this.dataprocessorClient = dataprocessorClient;
    }

    @GetMapping("/{id}")
    public String getAlert(@PathVariable String id) {
        String dataprocessorData = dataprocessorClient.fetchDataprocessor(id);        return "alert-service data for ID: " + id;
    }
}
