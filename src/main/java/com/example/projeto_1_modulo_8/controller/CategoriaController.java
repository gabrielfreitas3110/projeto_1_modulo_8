package com.example.projeto_1_modulo_8.controller;

import com.example.projeto_1_modulo_8.model.Categoria;
import com.example.projeto_1_modulo_8.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("categoria")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @PostMapping
    public void cadastrar(@RequestBody Categoria categoria) {
        categoriaService.cadastrar(categoria);
    }

    @GetMapping
    public ResponseEntity<List<Categoria>> listarTodas() {
        return ResponseEntity.ok(categoriaService.listarTodas());
    }

    @GetMapping("/{id}")
    public Categoria buscarPorId(@PathVariable("id") Long id) {
        return categoriaService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public void atualizarCategoria(
            @PathVariable ("id") Long id,
            @RequestBody Categoria categoria) {
        categoriaService.atualizarCategoria(id, categoria.getNome());
    }

    @DeleteMapping("/{id}")
    public void deletarCategoria(@PathVariable ("id") Long id) {
        categoriaService.deletarCategoria(id);
    }
}
