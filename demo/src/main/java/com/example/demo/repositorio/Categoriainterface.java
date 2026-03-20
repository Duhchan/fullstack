package com.example.demo.repositorio;

import com.example.demo.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Categoriainterface extends JpaRepository<Categoria,Integer> {
}
