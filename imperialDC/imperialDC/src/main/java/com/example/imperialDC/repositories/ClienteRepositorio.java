package com.example.imperialDC.repositories;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.imperialDC.models.Cliente;
import com.example.imperialDC.models.Pedido;
import com.example.imperialDC.helpers.MetodoPago;




@Repository
public interface ClienteRepositorio extends JpaRepository <Cliente, UUID>{

Optional <Cliente> findById(UUID id);

List <Cliente> findByPais (String pais);

List <Cliente> findByCiudad (String ciudad);

List <Cliente> findByMetodo_pago(MetodoPago metodo_pago);

List <Cliente> findByPedido (List<Pedido> pedido);


}
