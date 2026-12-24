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



}
