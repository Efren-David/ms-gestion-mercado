package com.ms.gestion_mercado.producto.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductoRequest {

    private String nombre;
    private String categoria;
    private Double precio;
    private int cantidad;

}
