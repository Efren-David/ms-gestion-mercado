package com.ms.gestion_mercado.producto.repository;

import com.ms.gestion_mercado.producto.entity.ProductoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository<ProductoEntity, Long> {

    //Buscar producto por nombre
    Optional<ProductoEntity> findByNombre(String nombre);

}