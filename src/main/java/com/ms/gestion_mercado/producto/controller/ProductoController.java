package com.ms.gestion_mercado.producto.controller;


import com.ms.gestion_mercado.dto.SuccessResponse;
import com.ms.gestion_mercado.producto.dto.ProductoRequest;
import com.ms.gestion_mercado.producto.dto.ProductoResponse;
import com.ms.gestion_mercado.producto.service.impl.ProductoServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@Tag(name = "Productos", description = "API para la administración de productos")
public class ProductoController {

    private final ProductoServiceImpl productoService;

    public ProductoController(ProductoServiceImpl productoService) {
        this.productoService = productoService;
    }


    @Operation(summary = "Obtener todos los productos")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Consulta realizada correctamente"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping
    public ResponseEntity<SuccessResponse<List<ProductoResponse>>> traerProductos() {
        List<ProductoResponse> responseBuilder = productoService.traerProductos();
        SuccessResponse<List<ProductoResponse>> response = new SuccessResponse<>("Consulta Exitosa", 0, responseBuilder);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }


    @Operation(summary = "Registrar un nuevo producto")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Producto registrado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PostMapping
    public ResponseEntity<SuccessResponse<ProductoResponse>> crearProducto(@RequestBody ProductoRequest request) {
        ProductoResponse creado = productoService.crearProducto(request);
        SuccessResponse<ProductoResponse> response = new SuccessResponse<>("Registro Exitoso", 0, creado);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @Operation(summary = "Actualizar un producto")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Producto actualizado correctamente"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<SuccessResponse<ProductoResponse>> actualizarProducto(@PathVariable Long id, @RequestBody ProductoRequest request) {
        ProductoResponse update = productoService.actualizarProducto(id, request);

        SuccessResponse<ProductoResponse> response = new SuccessResponse<>("Actualizacion exitosa", 0, update);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }


    @Operation(summary = "Eliminar un producto")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Producto eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarProducto(@PathVariable Long id) {
        productoService.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }

}
