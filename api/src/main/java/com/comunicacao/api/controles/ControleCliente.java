package com.comunicacao.api.controles;

import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.comunicacao.api.modelos.Cliente;
import com.comunicacao.api.security.AuthRequest;
import com.comunicacao.api.security.AuthResponse;

@RestController
@RequestMapping("/api-clientes")
public class ControleCliente {

    @GetMapping
    public ResponseEntity<List<Cliente>> listar(@RequestParam(required = false) String empresa) {
        RestTemplate rt = new RestTemplate();
        AuthRequest req = new AuthRequest();
        req.setUsername("admin");
        req.setPassword("password");
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<AuthRequest> entity = new HttpEntity<>(req, headers);
        ResponseEntity<AuthResponse> auth = rt.postForEntity("http://localhost:8080/auth/login", entity,
                AuthResponse.class);
        String token = auth.getBody().getToken();
        HttpHeaders h2 = new HttpHeaders();
        h2.setBearerAuth(token);
        ResponseEntity<List<Cliente>> resposta = rt.exchange(
                "http://localhost:8080/clientes" + (empresa != null ? "?empresa=" + empresa : ""), HttpMethod.GET,
                new HttpEntity<>(h2), new ParameterizedTypeReference<List<Cliente>>() {
                });
        return ResponseEntity.ok(resposta.getBody());
    }
}
