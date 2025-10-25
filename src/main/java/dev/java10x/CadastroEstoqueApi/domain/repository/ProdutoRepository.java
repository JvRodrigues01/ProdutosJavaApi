package dev.java10x.CadastroEstoqueApi.domain.repository;

import dev.java10x.CadastroEstoqueApi.domain.entity.Produto;

import java.util.List;
import java.util.Optional;

public interface ProdutoRepository {
    List<Produto> findAll();
    Optional<Produto> findById(Long id);
    Produto save(Produto produto);
    void deleteById(Long id);
}
