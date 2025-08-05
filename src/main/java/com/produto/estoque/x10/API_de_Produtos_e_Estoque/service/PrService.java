package com.produto.estoque.x10.API_de_Produtos_e_Estoque.service;

import com.produto.estoque.x10.API_de_Produtos_e_Estoque.model.Produto;
import com.produto.estoque.x10.API_de_Produtos_e_Estoque.repository.PrRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PrService {

    private final PrRepository repository;

    public PrService(PrRepository repository) {
        this.repository = repository;
    }

    public Produto save(Produto produto) {
        return repository.save(produto);
    }

    public List<Produto> listaProduto() {
        return repository.findAll();
    }

    public Produto buscarPorId(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    public List<Produto> buscarPorNome(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }

    public List<Produto> buscarPorCategoeia (Long id) {
        return repository.findByCategoriaId(id);
    }

}
