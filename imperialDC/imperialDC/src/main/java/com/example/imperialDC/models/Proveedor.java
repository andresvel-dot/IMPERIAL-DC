package com.example.imperialDC.models;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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

}
