package com.ms.gestion_mercado.sucursal.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SucursalRequest {
    private Long id;
    private String nombre;
    private String direccion;

}

