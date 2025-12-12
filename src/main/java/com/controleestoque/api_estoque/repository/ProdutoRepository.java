package com.controleestoque.api_estoque.model.repository;

import com.controleestoque.api_estoque.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    // Busca produtos pelo nome exato
    List<Produto> findByNome(String nome);

    // Busca produtos cujo nome contenha uma string (busca parcial, case insensitive)
    List<Produto> findByNomeContainingIgnoreCase(String nomeParcial);

    // Busca produtos por categoria ID (supondo que Produto tenha relacionamento com Categoria)
    List<Produto> findByCategoriaId(Long categoriaId);

    // Busca produtos por fornecedor ID (supondo que Produto tenha relacionamento com Fornecedor)
    List<Produto> findByFornecedoresId(Long fornecedorId);
}
