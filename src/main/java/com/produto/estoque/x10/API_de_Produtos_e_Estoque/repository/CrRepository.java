package com.produto.estoque.x10.API_de_Produtos_e_Estoque.repository;

import com.produto.estoque.x10.API_de_Produtos_e_Estoque.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface CrRepository extends JpaRepository<Categoria, Long> {

}
