package com.example.imperialDC.models;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import com.example.imperialDC.helpers.Estado;
import com.example.imperialDC.helpers.MetodoPago;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "pedidos")
public class Pedido {

@Id
@GeneratedValue (strategy = GenerationType.UUID)
private UUID id;

@Column (name = "fecha", nullable = false,  unique = false)
private LocalDateTime fecha;

@Enumerated (EnumType.STRING)
@Column (name = "estado", nullable = false, unique = false)
private Estado estado;

@Enumerated (EnumType.STRING)
@Column (name = "metodo_pago", nullable = false, unique = false)
private MetodoPago metodo_pago;

@ManyToOne
@JoinColumn (name = "id_cliente")
@JsonBackReference (value = "cliente-pedido")
private Cliente cliente;

@ManyToMany
@JoinTable(
    name = "pedido_producto",
    joinColumns = @JoinColumn(name = "id_pedido"),
    inverseJoinColumns = @JoinColumn(name = "id_producto")
)
@JsonManagedReference(value = "producto-pedido")
private List<Producto> producto;

public Pedido() {
}

public Pedido(UUID id, LocalDateTime fecha, Estado estado, MetodoPago metodo_pago, Cliente cliente,
        List<Producto> producto) {
    this.id = id;
    this.fecha = fecha;
    this.estado = estado;
    this.metodo_pago = metodo_pago;
    this.cliente = cliente;
    this.producto = producto;
}

public UUID getId() {
    return id;
}

public void setId(UUID id) {
    this.id = id;
}

public LocalDateTime getFecha() {
    return fecha;
}

public void setFecha(LocalDateTime fecha) {
    this.fecha = fecha;
}

public Estado getEstado() {
    return estado;
}

public void setEstado(Estado estado) {
    this.estado = estado;
}

public MetodoPago getMetodo_pago() {
    return metodo_pago;
}

public void setMetodo_pago(MetodoPago metodo_pago) {
    this.metodo_pago = metodo_pago;
}

public Cliente getCliente() {
    return cliente;
}

public void setCliente(Cliente cliente) {
    this.cliente = cliente;
}

public List<Producto> getProducto() {
    return producto;
}

public void setProducto(List<Producto> producto) {
    this.producto = producto;
}



}
