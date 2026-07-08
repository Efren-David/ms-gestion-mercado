package com.ms.gestion_mercado.producto.dto;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductoResponse {
    private Long id;
    private String nombre;
    private String categoria;
    private Double precio;
    private int cantidad;

}
