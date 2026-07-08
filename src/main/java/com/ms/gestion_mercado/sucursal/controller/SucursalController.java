package com.ms.gestion_mercado.sucursal.controller;

import com.ms.gestion_mercado.dto.SuccessResponse;
import com.ms.gestion_mercado.sucursal.dto.SucursalResponse;
import com.ms.gestion_mercado.sucursal.dto.SucursalRequest;
import com.ms.gestion_mercado.sucursal.service.impl.SucursalServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/sucursales")
public class SucursalController {

    private SucursalServiceImpl sucursalService;

    public SucursalController(SucursalServiceImpl sucursalService) {
        this.sucursalService = sucursalService;
    }

    @GetMapping
    public ResponseEntity<SuccessResponse<List<SucursalResponse>>> traerSucursales() {
        List<SucursalResponse> obtenerrSucursales = sucursalService.traerSucursales();
        SuccessResponse<List<SucursalResponse>> response = new SuccessResponse<>("Consulta Exitosa", 0, obtenerrSucursales);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping
    public ResponseEntity<SuccessResponse<SucursalResponse>> create(@RequestBody SucursalRequest request) {
        SucursalResponse created = sucursalService.crearSucursal(request);
        SuccessResponse<SucursalResponse> response = new SuccessResponse<>("Creado Exitosamente", 0, created);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SuccessResponse<SucursalResponse>> update(@PathVariable Long id, @RequestBody SucursalRequest request) {
        SucursalResponse update = sucursalService.actualizarSucursal(id, request);
        SuccessResponse<SucursalResponse> response = new SuccessResponse<>("Actualizado Correctamente", 0, update);
        return ResponseEntity.status(HttpStatus.OK).body(response);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        sucursalService.eliminarSucursal(id);
        return ResponseEntity.noContent().build();
    }
}
