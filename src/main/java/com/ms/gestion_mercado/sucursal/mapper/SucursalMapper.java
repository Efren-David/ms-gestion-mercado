package com.ms.gestion_mercado.sucursal.mapper;

import com.ms.gestion_mercado.sucursal.dto.SucursalResponse;
import com.ms.gestion_mercado.sucursal.entity.SucursalEntity;

public class SucursalMapper {

    //Mapeo de Sucursal a SucursalDTO
    public static SucursalResponse toDTO(SucursalEntity s) {
        if (s == null) return null;
        return SucursalResponse.builder()
                .id(s.getId())
                .nombre(s.getNombre())
                .direccion(s.getDireccion())
                .build();
    }
}
