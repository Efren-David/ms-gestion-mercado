package com.ms.gestion_mercado.sucursal.service;

import com.ms.gestion_mercado.sucursal.dto.SucursalResponse;
import com.ms.gestion_mercado.sucursal.dto.SucursalRequest;

import java.util.List;

public interface ISucursalService {

    List<SucursalResponse> traerSucursales();

    SucursalResponse crearSucursal(SucursalRequest request);

    SucursalResponse actualizarSucursal(Long id, SucursalRequest request);

    void eliminarSucursal(Long id);
}