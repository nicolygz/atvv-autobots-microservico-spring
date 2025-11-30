package com.comunicacao.api.controles;

import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.comunicacao.api.modelos.Usuario;

@RestController
public class ControleUsuario {

	@GetMapping("/todos-usuarios")
	public ResponseEntity<List<Usuario>> obterUsuarios() {
		RestTemplate rt = new RestTemplate();
		ResponseEntity<List<Usuario>> resposta = rt.exchange("http://localhost:8080/usuarios", HttpMethod.GET,
				null, new ParameterizedTypeReference<List<Usuario>>() {
				});
		return ResponseEntity.ok(resposta.getBody());
	}
}