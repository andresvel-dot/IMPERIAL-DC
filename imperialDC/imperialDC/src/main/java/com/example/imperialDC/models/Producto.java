package com.example.imperialDC.models;

import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table (name = "productos")
public class Producto {

@Id
@GeneratedValue (strategy = GenerationType.UUID)
private UUID id;

@Column (name = "nombre", nullable = false, unique = false)
private String nombre;

@Column (name = "marca", nullable = false, unique = false)
private String marca;

@Column (name = "descripcion", nullable = false, unique = false)
private String descripcion;

@Column (name = "stock", nullable = false, unique = false)
private Integer stock;

@Column (name = "precio", nullable = false, unique = false)
private Double precio;

@Column (name = "garantia", nullable = false, unique = false)
private String garantia;

@ManyToMany(mappedBy = "producto")
@JsonBackReference(value = "producto-pedido")
private List<Pedido> pedido;

@ManyToOne
@JoinColumn (name = "id_proveedor")
@JsonBackReference (value = "proveedor-producto")
private Proveedor proveedor;

public Producto() {
}

public Producto(UUID id, String nombre, String marca, String descripcion, Integer stock, Double precio, String garantia,
        List<Pedido> pedido, Proveedor proveedor) {
    this.id = id;
    this.nombre = nombre;
    this.marca = marca;
    this.descripcion = descripcion;
    this.stock = stock;
    this.precio = precio;
    this.garantia = garantia;
    this.pedido = pedido;
    this.proveedor = proveedor;
}

public UUID getId() {
    return id;
}

public void setId(UUID id) {
    this.id = id;
}

public String getNombre() {
    return nombre;
}

public void setNombre(String nombre) {
    this.nombre = nombre;
}

public String getMarca() {
    return marca;
}

public void setMarca(String marca) {
    this.marca = marca;
}

public String getDescripcion() {
    return descripcion;
}

public void setDescripcion(String descripcion) {
    this.descripcion = descripcion;
}

public Integer getStock() {
    return stock;
}

public void setStock(Integer stock) {
    this.stock = stock;
}

public Double getPrecio() {
    return precio;
}

public void setPrecio(Double precio) {
    this.precio = precio;
}

public String getGarantia() {
    return garantia;
}

public void setGarantia(String garantia) {
    this.garantia = garantia;
}

public List<Pedido> getPedido() {
    return pedido;
}

public void setPedido(List<Pedido> pedido) {
    this.pedido = pedido;
}

public Proveedor getProveedor() {
    return proveedor;
}

public void setProveedor(Proveedor proveedor) {
    this.proveedor = proveedor;
}



}
