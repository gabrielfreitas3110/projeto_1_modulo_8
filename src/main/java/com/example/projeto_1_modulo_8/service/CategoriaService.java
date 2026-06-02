package com.example.projeto_1_modulo_8.service;

import com.example.projeto_1_modulo_8.model.Categoria;
import com.example.projeto_1_modulo_8.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public void cadastrar(Categoria categoria) {
        categoriaRepository.save(categoria);
    }

    public List<Categoria> listarTodas() {
        return categoriaRepository.findAll();
    }

    public Categoria buscarPorId(Long id) {
        //return categoriaRepository.findById(id).get();
        Optional<Categoria> categoria = categoriaRepository.findById(id);
        return categoriaRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Categoria não encontrada"));
    }

    public void atualizarCategoria(Long id, String nome) {
        Categoria categoriaBase = buscarPorId(id);

        categoriaBase.setNome(nome);

        categoriaRepository.save(categoriaBase);
    }

    public void deletarCategoria(Long id) {
        categoriaRepository.deleteById(id);
    }
}
