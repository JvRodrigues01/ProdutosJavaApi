package dev.java10x.CadastroEstoqueApi.application.service;

import dev.java10x.CadastroEstoqueApi.domain.entity.Usuario;
import dev.java10x.CadastroEstoqueApi.domain.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Autowired
    public AuthService(UsuarioRepository usuarioRepository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional
    public Usuario registrar(String nome, String email, String senha) {
        // Validações
        if (usuarioRepository.existePorEmail(email)) {
            throw new IllegalArgumentException("Email já cadastrado");
        }

        // Criptografa a senha (similar ao Identity no .NET)
        String senhaCriptografada = passwordEncoder.encode(senha);

        // Cria o usuário
        Usuario usuario = new Usuario(nome, email, senhaCriptografada);

        // Salva no banco
        return usuarioRepository.salvar(usuario);
    }

    public String login(String email, String senha) {
        // Busca o usuário
        Usuario usuario = usuarioRepository.buscarPorEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Credenciais inválidas"));

        // Verifica se está ativo
        if (!usuario.isAtivo()) {
            throw new IllegalArgumentException("Usuário inativo");
        }

        // Valida a senha
        if (!passwordEncoder.matches(senha, usuario.getSenha())) {
            throw new IllegalArgumentException("Credenciais inválidas");
        }

        // Gera o token JWT
        return jwtService.gerarToken(usuario);
    }

    public Usuario buscarPorEmail(String email) {
        return usuarioRepository.buscarPorEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));
    }
}