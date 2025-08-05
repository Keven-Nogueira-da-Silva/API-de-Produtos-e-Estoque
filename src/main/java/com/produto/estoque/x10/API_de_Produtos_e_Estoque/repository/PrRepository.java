package com.produto.estoque.x10.API_de_Produtos_e_Estoque.repository;

import com.produto.estoque.x10.API_de_Produtos_e_Estoque.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PrRepository extends JpaRepository<Produto, Long> {

    List<Produto> findByNameContainingIgnoreCase(String name);
    List<Produto> findByCategoriaId(Long id);

}
