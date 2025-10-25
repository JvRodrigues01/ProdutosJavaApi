package dev.java10x.CadastroEstoqueApi.domain.repository;

import dev.java10x.CadastroEstoqueApi.domain.entity.Usuario;
import java.util.Optional;
import java.util.UUID;

public interface UsuarioRepository {
    Usuario salvar(Usuario usuario);
    Optional<Usuario> buscarPorId(UUID id);
    Optional<Usuario> buscarPorEmail(String email);
    boolean existePorEmail(String email);
    void deletar(UUID id);
}
