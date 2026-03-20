package com.example.demo.controller;

import com.example.demo.model.Categoria;
import com.example.demo.model.Producto;
import com.example.demo.repositorio.Categoriainterface;
import com.example.demo.repositorio.ProductoInterface;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping ("/api/v1/producto")
public class ProductoController {

    private final Categoriainterface categoriainterface;

    private final ProductoInterface productoInterface;

    public ProductoController(Categoriainterface categoriainterface, ProductoInterface productoInterface) {
        this.categoriainterface = categoriainterface;
        this.productoInterface = productoInterface;

    }
    @GetMapping("listarProducto")
    public ResponseEntity<?> listarProductos8(){
        return ResponseEntity.ok(productoInterface.findAll());
    }
    @PostMapping("addProducto")
    public ResponseEntity<?>addProducto (@RequestBody Producto nuevoProducto){
        Integer id_categoria = nuevoProducto.getCategoria().getId();
        Categoria categoria = categoriainterface.getReferenceById(id_categoria);
        nuevoProducto.setCategoria(categoria);
        Producto prodSave = productoInterface.save(nuevoProducto);
        return ResponseEntity.status(HttpStatus.CREATED).body(prodSave);
    }

}
