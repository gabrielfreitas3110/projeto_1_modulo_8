package com.example.projeto_1_modulo_8.service;

import com.example.projeto_1_modulo_8.model.Categoria;
import com.example.projeto_1_modulo_8.model.Produto;
import com.example.projeto_1_modulo_8.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final CategoriaService categoriaService;

    public ProdutoService(ProdutoRepository produtoRepository, CategoriaService categoriaService) {
        this.produtoRepository = produtoRepository;
        this.categoriaService = categoriaService;
    }

    public void cadastrar(Produto produto) {
        produtoRepository.save(produto);
    }

    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    public Produto buscarPorId(Long id) {
        //return categoriaRepository.findById(id).get();
        //Optional<Produto> produto = produtoRepository.findById(id);
        return produtoRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Produto não encontrada"));
    }

    public void atualizarProduto(Long id, Produto produtoAtualizar) {
        Produto produtoBase = buscarPorId(id);

        produtoBase.setNome(produtoAtualizar.getNome());
        produtoBase.setQuantidade(produtoAtualizar.getQuantidade());

        Categoria categoria = categoriaService.buscarPorId(produtoAtualizar.getCategoria().getId());
        produtoBase.setCategoria(categoria);

        produtoRepository.save(produtoBase);
    }

    public void deletarProduto(Long id) {
        produtoRepository.deleteById(id);
    }

}
