package dev.java10x.CadastroEstoqueApi.presentation.controller;

import dev.java10x.CadastroEstoqueApi.application.service.ProdutoService;
import dev.java10x.CadastroEstoqueApi.domain.entity.Produto;
import dev.java10x.CadastroEstoqueApi.domain.repository.UsuarioRepository;
import dev.java10x.CadastroEstoqueApi.infrastructure.mapper.ProdutoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {
    private final ProdutoService _service;
    private final ProdutoMapper _mapper;

    @Autowired
    public ProdutoController(ProdutoService service, ProdutoMapper mapper) {
        _service = service;
        _mapper = mapper;
    }

    @GetMapping
    public ResponseEntity<?> listarTodos() {
        var produtos = _service.listarTodos()
                .stream()
                .map(_mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(produtos);
    }

    @PostMapping
    public ResponseEntity<?> criar(@RequestBody Produto request) {
        var produto = _service.postAsync(request);
        return ResponseEntity.ok(request);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(Long id) {
        var produto = _service.getById(id);
        return ResponseEntity.ok(produto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(Long id) {
        _service.delete(id);
        return ResponseEntity.ok(id);
    }
}
