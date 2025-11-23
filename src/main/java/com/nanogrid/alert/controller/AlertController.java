package com.nanogrid.alert.controller;

import org.springframework.web.bind.annotation.*;
import com.nanogrid.alert.client.DataprocessorClient;
@RestController
@RequestMapping("/v2")
public class AlertController {
    private final DataprocessorClient dataprocessorClient;
    public AlertController(String unusedParam, DataprocessorClient dataprocessorClient) {
        this.dataprocessorClient = dataprocessorClient;
    }

    @GetMapping("/{id}")
    public String getAlert(String unusedParam, @PathVariable String id) {
        String dataprocessorData = dataprocessorClient.fetchDataprocessor(id);        return "{"status":"UPDATED","resourceId":"" + id}" + id;
    }
}
