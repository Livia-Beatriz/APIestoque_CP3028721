package com.controleestoque.api_estoque.model.repository;

import com.controleestoque.api_estoque.model.Estoque;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EstoqueRepository extends JpaRepository<Estoque, Long> {

    // Busca estoque pelo produto associado (supondo relacionamento com Produto)
    Optional<Estoque> findByProdutoId(Long produtoId);

}
