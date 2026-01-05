package com.example.ccbusinesslogic.identity;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;
import java.util.UUID;

@Service
public class IdentityClient {

    private final RestClient rest;

    public IdentityClient(@Value("${identity.base-url}") String baseUrl) {
        this.rest = RestClient.builder().baseUrl(baseUrl).build();
    }

    public IdentityUser validate(String bearerHeader) {
        Map<?, ?> resp = rest.post()
                .uri("/validate")
                .header("Authorization", bearerHeader)
                .retrieve()
                .body(Map.class);

        String id = (String) resp.get("id");          // sub din Keycloak
        String username = (String) resp.get("username");

        return new IdentityUser(UUID.fromString(id), username);
    }

    public record IdentityUser(UUID userId, String username) {}
}
