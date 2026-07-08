package com.ms.gestion_mercado.venta.mapper;

import com.ms.gestion_mercado.venta.dto.DetalleVentaDTO;
import com.ms.gestion_mercado.venta.dto.response.VentaResponse;
import com.ms.gestion_mercado.venta.entity.VentaEntity;

import java.util.stream.Collectors;

public class VentaMapper {

    public static VentaResponse toDTO(VentaEntity venta) {
        if (venta == null) return null;

        var detalle = venta.getDetalle().stream().map(det ->
                DetalleVentaDTO.builder()
                        .id(det.getProd().getId())
                        .nombreProd(det.getProd().getNombre())
                        .cantProd(det.getCantProd())
                        .precio(det.getPrecio())
                        .subtotal(det.getPrecio() * det.getCantProd())
                        .build()
        ).collect(Collectors.toList());

        var total = detalle.stream()
                .map(DetalleVentaDTO::getSubtotal)
                .reduce(0.0, Double::sum);

        return VentaResponse.builder()
                .id(venta.getId())
                .fecha(venta.getFecha())
                .idSucursal(venta.getSucursal().getId())
                .estado(venta.getEstado())
                .detalle(detalle)
                .total(total)
                .build();
    }
}
