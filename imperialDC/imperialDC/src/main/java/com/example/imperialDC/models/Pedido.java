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


}
