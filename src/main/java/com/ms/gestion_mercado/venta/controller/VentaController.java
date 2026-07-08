package com.ms.gestion_mercado.venta.controller;

import com.ms.gestion_mercado.dto.SuccessResponse;
import com.ms.gestion_mercado.venta.dto.VentaRequest;
import com.ms.gestion_mercado.venta.dto.response.VentaResponse;
import com.ms.gestion_mercado.venta.service.impl.VentaServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.HTML;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {


    private VentaServiceImpl ventaService;

    public VentaController(VentaServiceImpl ventaService) {
        this.ventaService = ventaService;
    }

    @GetMapping
    public ResponseEntity<List<VentaResponse>> traerVentas() {
        return ResponseEntity.ok(ventaService.traerVentas());
    }

    @PostMapping
    public ResponseEntity<SuccessResponse<VentaResponse>> create(@RequestBody VentaRequest request) {
        VentaResponse created = ventaService.crearVenta(request);
        SuccessResponse<VentaResponse> response = new SuccessResponse<>("Creado Exitosamente", 0, created);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @PutMapping("/{id}")
    public ResponseEntity<SuccessResponse<VentaResponse>> actualizar(@PathVariable Long id, @RequestBody VentaRequest request) {
        VentaResponse update = ventaService.actualizarVenta(id, request);

        SuccessResponse<VentaResponse> response = new SuccessResponse<>("Update", 0, update);
        return ResponseEntity.status(HttpStatus.OK).body(response);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        ventaService.eliminarVenta(id);
        return ResponseEntity.noContent().build();
    }


}
