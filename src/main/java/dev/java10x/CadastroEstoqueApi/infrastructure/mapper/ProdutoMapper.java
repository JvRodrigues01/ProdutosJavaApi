package dev.java10x.CadastroEstoqueApi.infrastructure.mapper;

import dev.java10x.CadastroEstoqueApi.domain.entity.Produto;
import dev.java10x.CadastroEstoqueApi.presentation.dto.ProdutoRequest;
import dev.java10x.CadastroEstoqueApi.presentation.dto.ProdutoResponse;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ProdutoMapper {
    ProdutoMapper INSTANCE = Mappers.getMapper(ProdutoMapper.class);

    Produto toEntity(ProdutoRequest request);
    ProdutoResponse toResponse(Produto produto);
}