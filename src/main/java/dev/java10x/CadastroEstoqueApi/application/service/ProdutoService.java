package dev.java10x.CadastroEstoqueApi.application.service;

import dev.java10x.CadastroEstoqueApi.domain.entity.Produto;
import dev.java10x.CadastroEstoqueApi.domain.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {
    private final ProdutoRepository _repository;

    @Autowired
    public ProdutoService(ProdutoRepository repository) {
        _repository = repository;
    }

    public List<Produto> listarTodos() {
        return _repository.findAll();
    }

    public Produto postAsync(Produto produto) {
        return _repository.save(produto);
    }

    public Optional<Produto> getById(Long id) {
        return _repository.findById(id);
    }

    public void delete(Long id) {
        _repository.deleteById(id);
    }
}
