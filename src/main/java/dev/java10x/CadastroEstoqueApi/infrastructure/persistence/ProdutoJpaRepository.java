package dev.java10x.CadastroEstoqueApi.infrastructure.persistence;

import dev.java10x.CadastroEstoqueApi.domain.entity.Produto;
import dev.java10x.CadastroEstoqueApi.domain.repository.ProdutoRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@Transactional
public interface ProdutoJpaRepository extends JpaRepository<Produto, Long>, ProdutoRepository {

}
