package com.ms.gestion_mercado.sucursal.repository;

import com.ms.gestion_mercado.sucursal.entity.SucursalEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SucursalRepository extends JpaRepository<SucursalEntity, Long> {
}
