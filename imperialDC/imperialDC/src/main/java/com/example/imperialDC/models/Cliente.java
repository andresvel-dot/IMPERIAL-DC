package com.example.imperialDC.models;

import java.util.List;
import java.util.UUID;

import com.example.imperialDC.helpers.MetodoPago;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "clientes")
public class Cliente {

@Id
@GeneratedValue (strategy = GenerationType.UUID)
private UUID id;

@Column (name = "nombre", nullable = false, unique = false, length = 80)
private String nombre;

@Column (name = "documento", nullable = false, unique = true, length = 10)
private String documento;

@Column (name = "correo", nullable = false, unique = true)
private String correo;

@Column (name = "contrasenia_hash", nullable = false, unique = false, length = 10)
private String contrasenia_hash;

@Column (name = "pais", nullable = false, unique = false)
private String pais;

@Column (name = "ciudad", nullable = false, unique = false)
private String ciudad;

@Column (name = "direccion", nullable = false, unique = false)
private String direccion;

@Enumerated (EnumType.STRING)
@Column (name = "metodo_pago", nullable = false, unique = false)
private MetodoPago metodo_pago;

@OneToMany(mappedBy = "cliente")
@JsonManagedReference (value = "cliente-pedido")
private List<Pedido> pedido;

public Cliente() {
}

public Cliente(UUID id, String nombre, String documento, String correo, String contrasenia_hash, String pais,
        String ciudad, String direccion, MetodoPago metodo_pago, List<Pedido> pedido) {
    this.id = id;
    this.nombre = nombre;
    this.documento = documento;
    this.correo = correo;
    this.contrasenia_hash = contrasenia_hash;
    this.pais = pais;
    this.ciudad = ciudad;
    this.direccion = direccion;
    this.metodo_pago = metodo_pago;
    this.pedido = pedido;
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

public String getPais() {
    return pais;
}

public void setPais(String pais) {
    this.pais = pais;
}

public String getCiudad() {
    return ciudad;
}

public void setCiudad(String ciudad) {
    this.ciudad = ciudad;
}

public String getDireccion() {
    return direccion;
}

public void setDireccion(String direccion) {
    this.direccion = direccion;
}

public MetodoPago getMetodo_pago() {
    return metodo_pago;
}

public void setMetodo_pago(MetodoPago metodo_pago) {
    this.metodo_pago = metodo_pago;
}

public List<Pedido> getPedido() {
    return pedido;
}

public void setPedido(List<Pedido> pedido) {
    this.pedido = pedido;
}



}
