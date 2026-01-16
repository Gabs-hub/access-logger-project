
package com.example.accesslog.service;

import com.example.accesslog.model.GeoIPResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class GeoIPService {

    private final RestClient client = RestClient.create();

    public GeoIPResponse lookup(String ip) {
        try {
            return client.get()
                    .uri("http://ip-api.com/json/{ip}", ip)
                    .retrieve()
                    .body(GeoIPResponse.class);
        } catch (Exception e) {
            return null;
        }
    }
}
