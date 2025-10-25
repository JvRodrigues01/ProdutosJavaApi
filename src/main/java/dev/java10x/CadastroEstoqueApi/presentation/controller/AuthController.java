package dev.java10x.CadastroEstoqueApi.presentation.controller;

import dev.java10x.CadastroEstoqueApi.application.service.AuthService;
import dev.java10x.CadastroEstoqueApi.domain.entity.Usuario;
import dev.java10x.CadastroEstoqueApi.presentation.dto.AuthResponse;
import dev.java10x.CadastroEstoqueApi.presentation.dto.LoginRequest;
import dev.java10x.CadastroEstoqueApi.presentation.dto.RegistroRequest;
import dev.java10x.CadastroEstoqueApi.presentation.dto.UsuarioResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*") // Configure conforme necessário
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/registro")
    public ResponseEntity<?> registrar(@RequestBody RegistroRequest request) {
        try {
            Usuario usuario = authService.registrar(
                    request.getNome(),
                    request.getEmail(),
                    request.getSenha()
            );

            UsuarioResponse usuarioResponse = new UsuarioResponse(
                    usuario.getId().toString(),
                    usuario.getNome(),
                    usuario.getEmail(),
                    usuario.isAtivo()
            );

            return ResponseEntity.status(HttpStatus.CREATED).body(usuarioResponse);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            // Realiza o login e obtém o token
            String token = authService.login(request.getEmail(), request.getSenha());

            // Busca os dados do usuário
            Usuario usuario = authService.buscarPorEmail(request.getEmail());

            UsuarioResponse usuarioResponse = new UsuarioResponse(
                    usuario.getId().toString(),
                    usuario.getNome(),
                    usuario.getEmail(),
                    usuario.isAtivo()
            );

            AuthResponse response = new AuthResponse(token, usuarioResponse);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ErrorResponse(e.getMessage()));
        }
    }

    // Classe auxiliar para respostas de erro
    private static class ErrorResponse {
        private String mensagem;

        public ErrorResponse(String mensagem) {
            this.mensagem = mensagem;
        }

        public String getMensagem() { return mensagem; }
        public void setMensagem(String mensagem) { this.mensagem = mensagem; }
    }
}