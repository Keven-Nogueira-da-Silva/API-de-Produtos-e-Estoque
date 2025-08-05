package com.produto.estoque.x10.API_de_Produtos_e_Estoque.service;

import com.produto.estoque.x10.API_de_Produtos_e_Estoque.model.Categoria;
import com.produto.estoque.x10.API_de_Produtos_e_Estoque.repository.CrRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CrService {

    private final CrRepository crReposytory;

    public CrService(CrRepository crReposytory) {
        this.crReposytory = crReposytory;
    }

    public Categoria save(Categoria categoria) {
        return crReposytory.save(categoria);
    }

    public List<Categoria> list() {
        return crReposytory.findAll();
    }

    public Categoria buscarCategoria(Long id) {
        return crReposytory.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));
    }




}
