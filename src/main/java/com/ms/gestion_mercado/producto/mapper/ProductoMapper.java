package com.ms.gestion_mercado.producto.mapper;

import com.ms.gestion_mercado.producto.dto.ProductoRequest;
import com.ms.gestion_mercado.producto.dto.ProductoResponse;
import com.ms.gestion_mercado.producto.entity.ProductoEntity;

public class ProductoMapper {

    // =====================================================
    // MAPPERS DE PRODUCTO
    // =====================================================

    //    Mappeo de ProductoEntity a ProductoDTO
    public static ProductoResponse toDTO(ProductoEntity productoEntity) {

        if (productoEntity == null) return null;

        return ProductoResponse.builder().
                id(productoEntity.getId())
                .cantidad(productoEntity.getCantidad())
                .precio(productoEntity.getPrecio())
                .nombre(productoEntity.getNombre())
                .categoria(productoEntity.getCategoria())
                .build();
    }

    // Mapea un ProductoDTO a ProductoEntity
    public static ProductoEntity toEntity(ProductoRequest request) {

        if (request == null) return null;

        return ProductoEntity.builder()
                .nombre(request.getNombre())
                .categoria(request.getCategoria())
                .precio(request.getPrecio())
                .cantidad(request.getCantidad())
                .build();
    }

    // Actualiza los datos de una entidad ProductoEntity con la información del ProductoDTO
    public static void updateEntity(
            ProductoRequest request,
            ProductoEntity entity) {

        entity.setNombre(request.getNombre());
        entity.setCategoria(request.getCategoria());
        entity.setCantidad(request.getCantidad());
        entity.setPrecio(request.getPrecio());
    }
}
