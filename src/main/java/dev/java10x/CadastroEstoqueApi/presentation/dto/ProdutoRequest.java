package dev.java10x.CadastroEstoqueApi.presentation.dto;

import lombok.Data;

@Data
public class ProdutoRequest {
    private String nome;
    private Double preco;
}
