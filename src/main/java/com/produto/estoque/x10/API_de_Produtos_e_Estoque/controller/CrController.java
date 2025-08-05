package com.produto.estoque.x10.API_de_Produtos_e_Estoque.controller;


import com.produto.estoque.x10.API_de_Produtos_e_Estoque.model.Categoria;
import com.produto.estoque.x10.API_de_Produtos_e_Estoque.service.CrService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/categorias")
public class CrController {

    private final CrService service;

    public CrController(CrService service) {
        this.service = service;
    }

    @PostMapping
    public Categoria create(@RequestBody Categoria categoria) {
        return service.save(categoria);
    }

    @GetMapping("/{id}")
    public Categoria buscaPorId(@PathVariable Long id) {
        return service.buscarCategoria(id);
    }


}
