package com.example.projeto_1_modulo_8.controller;

import com.example.projeto_1_modulo_8.model.Categoria;
import com.example.projeto_1_modulo_8.model.Produto;
import com.example.projeto_1_modulo_8.service.CategoriaService;
import com.example.projeto_1_modulo_8.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("produto")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @PostMapping
    public void cadastrar(@RequestBody Produto produto) {
        produtoService.cadastrar(produto);
    }

    @GetMapping
    public ResponseEntity<List<Produto>> listarTodos() {
        return ResponseEntity.ok(produtoService.listarTodos());
    }

    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable("id") Long id) {
        return produtoService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public void atualizarProduto(
            @PathVariable ("id") Long id,
            @RequestBody Produto produto) {
        produtoService.atualizarProduto(id, produto);
    }

    @DeleteMapping("/{id}")
    public void deletarProduto(@PathVariable ("id") Long id) {
        produtoService.deletarProduto(id);
    }
}
