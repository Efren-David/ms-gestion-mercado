package com.ms.gestion_mercado.venta.service;

import com.ms.gestion_mercado.venta.dto.VentaRequest;
import com.ms.gestion_mercado.venta.dto.response.VentaResponse;

import java.util.List;

public interface IVentaService {

    List<VentaResponse> traerVentas();

    VentaResponse crearVenta(VentaRequest request);

    VentaResponse actualizarVenta(Long id, VentaRequest request);

    void eliminarVenta(Long id);
}