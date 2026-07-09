package com.ms.gestion_mercado.sucursal.controller;

import com.ms.gestion_mercado.dto.SuccessResponse;
import com.ms.gestion_mercado.sucursal.dto.SucursalResponse;
import com.ms.gestion_mercado.sucursal.dto.SucursalRequest;
import com.ms.gestion_mercado.sucursal.service.impl.SucursalServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/sucursales")
@Tag(name = "Sucursal", description = "API para la administración de Sucursales")
public class SucursalController {

    private SucursalServiceImpl sucursalService;

    public SucursalController(SucursalServiceImpl sucursalService) {
        this.sucursalService = sucursalService;
    }

    @Operation(summary = "Obtener todas las sucursales")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Consulta realizada correctamente"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping
    public ResponseEntity<SuccessResponse<List<SucursalResponse>>> traerSucursales() {
        List<SucursalResponse> obtenerrSucursales = sucursalService.traerSucursales();
        SuccessResponse<List<SucursalResponse>> response = new SuccessResponse<>("Consulta Exitosa", 0, obtenerrSucursales);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Operation(summary = "Registrar una nueva sucursal")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Sucursal registrado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PostMapping
    public ResponseEntity<SuccessResponse<SucursalResponse>> create(@RequestBody SucursalRequest request) {
        SucursalResponse created = sucursalService.crearSucursal(request);
        SuccessResponse<SucursalResponse> response = new SuccessResponse<>("Creado Exitosamente", 0, created);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @Operation(summary = "Actualizar una sucursal")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Sucursal actualizado correctamente"),
            @ApiResponse(responseCode = "404", description = "Sucursal no encontrada")
    })
    @PutMapping("/{id}")
    public ResponseEntity<SuccessResponse<SucursalResponse>> update(@PathVariable Long id, @RequestBody SucursalRequest request) {
        SucursalResponse update = sucursalService.actualizarSucursal(id, request);
        SuccessResponse<SucursalResponse> response = new SuccessResponse<>("Actualizado Correctamente", 0, update);
        return ResponseEntity.status(HttpStatus.OK).body(response);

    }


    @Operation(summary = "Eliminar una sucursal")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Sucursal eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "Sucursal no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        sucursalService.eliminarSucursal(id);
        return ResponseEntity.noContent().build();
    }
}
