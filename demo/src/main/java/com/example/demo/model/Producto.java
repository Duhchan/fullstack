package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
@Table(name= "producto")
public class Producto {
    @Id
    private Integer id;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY, optional = false)//relacio mas debil
    @JoinColumn (name = "id_Categoria", nullable = false)
    private Categoria categoria;//relacion con la clase categoria

    @JoinColumn(nullable = false)
    private String nombre;

    @JoinColumn(nullable = false)
    private Integer precio;

    @JoinColumn(nullable = false)
    private Integer stock;

    public Producto(Integer id, Categoria categoria, String nombre, Integer precio, Integer stock) {
        this.id = id;
        this.categoria = categoria;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }
    public Producto(Integer id, Integer id_categoria, String nombre, Integer precio, Integer stock) {
        this.id = id;
        setID_categoria(id_categoria);
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }
    @JsonProperty("id_categoria")
    public Integer getId_categoria(){
        return categoria == null ? null : categoria.getId();
    }
    @JsonProperty("id_categoria")
    public void setID_categoria(Integer idCategoria){
        this.categoria = (idCategoria == null)? null : new Categoria (idCategoria,null);
    }
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getPrecio() {
        return precio;
    }

    public void setPrecio(Integer precio) {
        this.precio = precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;

    }
}
