package com.example.imperialDC.models;

import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table (name = "proveedor")
public class Proveedor {

@Id
@GeneratedValue (strategy = GenerationType.UUID)
private UUID id;

@Column (name = "nombre", nullable = false, unique = false, length = 80)
private String nombre;

@Column (name = "documento", nullable = false, unique = false, length = 10)
private String documento;

@Column (name = "correo", nullable = false, unique = true)
private String correo;

@Column (name = "contrasenia_hash", nullable = false, unique = true, length = 8)
private String contrasenia_hash;

@OneToMany (mappedBy = "proveedor")
@JsonManagedReference (value = "proveedor-producto")
private List<Producto> producto;

public Proveedor() {
}

public Proveedor(UUID id, String nombre, String documento, String correo, String contrasenia_hash,
        List<Producto> producto) {
    this.id = id;
    this.nombre = nombre;
    this.documento = documento;
    this.correo = correo;
    this.contrasenia_hash = contrasenia_hash;
    this.producto = producto;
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

public String getDocumento() {
    return documento;
}

public void setDocumento(String documento) {
    this.documento = documento;
}

public String getCorreo() {
    return correo;
}

public void setCorreo(String correo) {
    this.correo = correo;
}

public String getContrasenia_hash() {
    return contrasenia_hash;
}

public void setContrasenia_hash(String contrasenia_hash) {
    this.contrasenia_hash = contrasenia_hash;
}

public List<Producto> getProducto() {
    return producto;
}

public void setProducto(List<Producto> producto) {
    this.producto = producto;
}




}
