package com.comunicacao.api.modelos;

import lombok.Data;

@Data
public class Cliente {
    private Long id;
    private String nome;
    private String documento;
    private String telefone;
    private String endereco;
    private String empresa;
}
