package com.ms.gestion_mercado.producto.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Información necesaria para la respuesta de un producto")
public class ProductoResponse {

    @Schema(description = "ID del producto", example = "1")
    private Long id;
    @Schema(description = "Nombre del producto", example = "Coca Cola 600 ml")
    private String nombre;

    @Schema(description = "Categoria del producto del producto", example = "Coca Cola 600 ml")
    private String categoria;

    @Schema(description = "Precio del producto", example = "25.50")
    private Double precio;
    
    @Schema(description = "Cantidad disponible", example = "100")
    private int cantidad;

}
