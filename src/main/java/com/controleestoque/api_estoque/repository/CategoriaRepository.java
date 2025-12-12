package com.controleestoque.api_estoque.model.repository;

import com.controleestoque.api_estoque.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    // Busca categoria pelo nome exato
    Categoria findByNome(String nome);

}
