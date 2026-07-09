package com.ms.gestion_mercado.venta.controller;

import com.ms.gestion_mercado.dto.SuccessResponse;
import com.ms.gestion_mercado.venta.dto.VentaRequest;
import com.ms.gestion_mercado.venta.dto.response.VentaResponse;
import com.ms.gestion_mercado.venta.service.impl.VentaServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.HTML;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/ventas")
@Tag(name = "Ventas", description = "API para la administración de Ventas")
public class VentaController {


    private VentaServiceImpl ventaService;

    public VentaController(VentaServiceImpl ventaService) {
        this.ventaService = ventaService;
    }

    @Operation(summary = "Obtener todas las ventas")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Consulta realizada correctamente"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping
    public ResponseEntity<List<VentaResponse>> traerVentas() {
        return ResponseEntity.ok(ventaService.traerVentas());
    }


    @Operation(summary = "Registrar una nueva venta")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Venta registrada correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PostMapping
    public ResponseEntity<SuccessResponse<VentaResponse>> create(@RequestBody VentaRequest request) {
        VentaResponse created = ventaService.crearVenta(request);
        SuccessResponse<VentaResponse> response = new SuccessResponse<>("Creado Exitosamente", 0, created);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }


    @Operation(summary = "Actualizar una venta")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Venta actualizada correctamente"),
            @ApiResponse(responseCode = "404", description = "Venta no encontrada")
    })
    @PutMapping("/{id}")
    public ResponseEntity<SuccessResponse<VentaResponse>> actualizar(@PathVariable Long id, @RequestBody VentaRequest request) {
        VentaResponse update = ventaService.actualizarVenta(id, request);

        SuccessResponse<VentaResponse> response = new SuccessResponse<>("Update", 0, update);
        return ResponseEntity.status(HttpStatus.OK).body(response);

    }


    @Operation(summary = "Eliminar una venta")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Venta eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "Venta no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        ventaService.eliminarVenta(id);
        return ResponseEntity.noContent().build();
    }


}
