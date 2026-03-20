package com.example.demo.repositorio;

import com.example.demo.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoInterface extends JpaRepository<Producto, Integer> {
}
