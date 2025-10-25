package dev.java10x.CadastroEstoqueApi.presentation.dto;

import lombok.Data;

@Data
public class ProdutoResponse {
    private Long id;
    private String nome;
    private Double preco;
}
