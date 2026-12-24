package com.example.imperialDC.repositories;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.imperialDC.helpers.Estado;
import com.example.imperialDC.models.Pedido;
import java.time.LocalDateTime;
import com.example.imperialDC.helpers.MetodoPago;


@Repository
public interface PedidoRepositorio extends JpaRepository <Pedido, UUID>{

Optional <Pedido> findById(UUID id);

List <Pedido> findByFecha(LocalDateTime fecha);

List <Pedido> findByEstado (Estado estado);

List <Pedido> findByMetodo_Pago(MetodoPago metodo_pago);


}
