package com.example.imperialDC.repositories;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.imperialDC.models.Producto;

@Repository
public interface ProductoRepositorio extends JpaRepository <Producto, UUID> {

Optional <Producto> findById(UUID id);

List <Producto> findByNombre(String nombre);

List <Producto> findByMarca (String marca);

List <Producto> findByStock (Integer stock);

List <Producto> findByPrecio (Double precio);

Optional <Producto> findByGarantia (String garantia);

}
