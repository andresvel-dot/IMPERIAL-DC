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



}
