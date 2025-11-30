package com.comunicacao.sistema.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.comunicacao.sistema.entidades.Veiculo;
import com.comunicacao.sistema.repositorios.RepositorioVeiculo;

@RestController
@RequestMapping("/veiculos")
public class ControleVeiculo {

    @Autowired
    private RepositorioVeiculo repositorio;

    @GetMapping
    public ResponseEntity<?> listar(@RequestParam(required = false) String empresa) {
        List<Veiculo> list = (empresa == null) ? repositorio.findAll() : repositorio.findByEmpresa(empresa);
        return ResponseEntity.ok(list);
    }
}
