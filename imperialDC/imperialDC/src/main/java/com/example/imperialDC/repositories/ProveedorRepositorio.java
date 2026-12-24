package com.example.imperialDC.repositories;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.imperialDC.models.Proveedor;



@Repository
public interface ProveedorRepositorio extends JpaRepository <Proveedor, UUID> {

Optional <Proveedor> findById(UUID id);

Optional <Proveedor> findByNombre (String nombre);

Optional <Proveedor> findByCorreo (String correo);


}
