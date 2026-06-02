package com.example.projeto_1_modulo_8.repository;

import com.example.projeto_1_modulo_8.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
