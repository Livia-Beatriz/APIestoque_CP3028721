package com.controleestoque.api_estoque.model.repository;

import com.controleestoque.api_estoque.model.Fornecedor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FornecedorRepository extends JpaRepository<Fornecedor, Long> {

    // Busca fornecedor pelo nome exato
    Fornecedor findByNome(String nome);

    // Busca fornecedores cujo nome contenha uma string (busca parcial)
    List<Fornecedor> findByNomeContainingIgnoreCase(String nomeParcial);

    // Busca fornecedores pelo CNPJ (campo único)
    Fornecedor findByCnpj(String cnpj);
}
