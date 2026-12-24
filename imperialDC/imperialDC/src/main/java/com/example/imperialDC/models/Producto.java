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


}
