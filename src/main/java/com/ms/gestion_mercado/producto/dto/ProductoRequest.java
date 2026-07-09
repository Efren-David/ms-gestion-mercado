package com.ms.gestion_mercado.producto.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder


@Schema(description = "Información necesaria para registrar un producto")
public class ProductoRequest {

    @Schema(description = "Nombre del producto", example = "Coca Cola 600 ml")
    private String nombre;

    @Schema(description = "Categoria del producto", example = "Bebidas")
    private String categoria;

    @Schema(description = "Precio del producto", example = "25.50")
    private Double precio;

    @Schema(description = "Cantidad disponible", example = "100")
    private int cantidad;

}
