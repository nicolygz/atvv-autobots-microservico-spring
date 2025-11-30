package com.comunicacao.api.controles;

import java.time.LocalDate;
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
import org.springframework.format.annotation.DateTimeFormat;

import com.comunicacao.api.security.AuthRequest;
import com.comunicacao.api.security.AuthResponse;

@RestController
@RequestMapping("/api-vendas")
public class ControleVenda {

    @GetMapping
    public ResponseEntity<List<?>> listar(@RequestParam String empresa,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fim) {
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
        String url = String.format("http://localhost:8080/vendas?empresa=%s&inicio=%s&fim=%s", empresa, inicio, fim);
        ResponseEntity<List<?>> resposta = rt.exchange(url, HttpMethod.GET, new HttpEntity<>(h2),
                new ParameterizedTypeReference<List<?>>() {
                });
        return ResponseEntity.ok(resposta.getBody());
    }
}
