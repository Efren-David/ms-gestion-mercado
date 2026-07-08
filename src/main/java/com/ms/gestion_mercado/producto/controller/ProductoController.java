package com.ms.gestion_mercado.producto.controller;


import com.ms.gestion_mercado.dto.SuccessResponse;
import com.ms.gestion_mercado.producto.dto.ProductoRequest;
import com.ms.gestion_mercado.producto.dto.ProductoResponse;
import com.ms.gestion_mercado.producto.service.impl.ProductoServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoServiceImpl productoService;

    public ProductoController(ProductoServiceImpl productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public ResponseEntity<SuccessResponse<List<ProductoResponse>>> traerProductos() {
        List<ProductoResponse> responseBuilder = productoService.traerProductos();
        SuccessResponse<List<ProductoResponse>> response = new SuccessResponse<>("Consulta Exitosa", 0, responseBuilder);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping
    public ResponseEntity<SuccessResponse<ProductoResponse>> crearProducto(@RequestBody ProductoRequest request) {
        ProductoResponse creado = productoService.crearProducto(request);
        SuccessResponse<ProductoResponse> response = new SuccessResponse<>("Registro Exitoso", 0, creado);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @PutMapping("/{id}")
    public ResponseEntity<SuccessResponse<ProductoResponse>> actualizarProducto(@PathVariable Long id, @RequestBody ProductoRequest request) {
        ProductoResponse update = productoService.actualizarProducto(id, request);

        SuccessResponse<ProductoResponse> response = new SuccessResponse<>("Actualizacion exitosa", 0, update);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarProducto(@PathVariable Long id) {
        productoService.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }

}
