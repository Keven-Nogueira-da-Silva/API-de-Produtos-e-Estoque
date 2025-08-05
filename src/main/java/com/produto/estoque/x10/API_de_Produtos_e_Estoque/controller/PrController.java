package com.produto.estoque.x10.API_de_Produtos_e_Estoque.controller;

import com.produto.estoque.x10.API_de_Produtos_e_Estoque.model.Categoria;
import com.produto.estoque.x10.API_de_Produtos_e_Estoque.model.Produto;
import com.produto.estoque.x10.API_de_Produtos_e_Estoque.service.CrService;
import com.produto.estoque.x10.API_de_Produtos_e_Estoque.service.PrService;
import org.springframework.web.bind.annotation.*;

import java.util.Calendar;
import java.util.List;

@RestController
@RequestMapping("/produtos")
public class PrController {

    private final PrService pdService;
    private final CrService crService;

    public PrController(PrService pdService, CrService crService) {
        this.pdService = pdService;
        this.crService = crService;
    }

    @GetMapping
    public List<Produto> List() {
        return pdService.listaProduto();
    }

    @PostMapping
    public Produto create(@RequestBody Produto produto) {
        return pdService.save(produto);
    }

    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable Long id) {
        return pdService.buscarPorId(id);
    }

    @GetMapping("/buscar")
    public List<Produto> buscarPorNome(@RequestParam String name) {
        return pdService.buscarPorNome(name);
    }

    @GetMapping("/categoria/{categoriaId}")
    public List<Produto> buscarPorCategria(@PathVariable Long id) {
        Categoria categoria = crService.buscarCategoria(id);
        return pdService.buscarPorCategoeia(id);
    }




}
