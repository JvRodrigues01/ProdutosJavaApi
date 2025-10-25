package dev.java10x.CadastroEstoqueApi.infrastructure.persistence;

import dev.java10x.CadastroEstoqueApi.domain.entity.Usuario;
import dev.java10x.CadastroEstoqueApi.domain.repository.UsuarioRepository;
import dev.java10x.CadastroEstoqueApi.infrastructure.persistence.entity.UsuarioEntity;
import jakarta.persistence.*;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.UUID;

@Repository
public class UsuarioJpaRepository implements UsuarioRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Usuario salvar(Usuario usuario) {
        UsuarioEntity entity = toEntity(usuario);
        if (entity.getId() == null) {
            entityManager.persist(entity);
        } else {
            entity = entityManager.merge(entity);
        }
        return toDomain(entity);
    }

    @Override
    public Optional<Usuario> buscarPorId(UUID id) {
        UsuarioEntity entity = entityManager.find(UsuarioEntity.class, id);
        return Optional.ofNullable(entity).map(this::toDomain);
    }

    @Override
    public Optional<Usuario> buscarPorEmail(String email) {
        try {
            UsuarioEntity entity = entityManager
                    .createQuery("SELECT u FROM UsuarioEntity u WHERE u.email = :email", UsuarioEntity.class)
                    .setParameter("email", email)
                    .getSingleResult();
            return Optional.of(toDomain(entity));
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    @Override
    public boolean existePorEmail(String email) {
        Long count = entityManager
                .createQuery("SELECT COUNT(u) FROM UsuarioEntity u WHERE u.email = :email", Long.class)
                .setParameter("email", email)
                .getSingleResult();
        return count > 0;
    }

    @Override
    public void deletar(UUID id) {
        UsuarioEntity entity = entityManager.find(UsuarioEntity.class, id);
        if (entity != null) {
            entityManager.remove(entity);
        }
    }

    // Métodos auxiliares de conversão
    private UsuarioEntity toEntity(Usuario usuario) {
        UsuarioEntity entity = new UsuarioEntity();
        entity.setId(usuario.getId());
        entity.setNome(usuario.getNome());
        entity.setEmail(usuario.getEmail());
        entity.setSenha(usuario.getSenha());
        entity.setAtivo(usuario.isAtivo());
        entity.setDataCriacao(usuario.getDataCriacao());
        entity.setDataAtualizacao(usuario.getDataAtualizacao());
        return entity;
    }

    private Usuario toDomain(UsuarioEntity entity) {
        return new Usuario(
                entity.getId(),
                entity.getNome(),
                entity.getEmail(),
                entity.getSenha(),
                entity.isAtivo(),
                entity.getDataCriacao(),
                entity.getDataAtualizacao()
        );
    }
}