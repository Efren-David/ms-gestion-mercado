package com.ms.gestion_mercado.venta.entity;

import com.ms.gestion_mercado.producto.entity.ProductoEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class DetalleVentaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Venta
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ventaId")
    private VentaEntity venta;

    //Producto
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "productoId")
    private ProductoEntity prod;
    private Integer cantProd;
    private Double precio;
}
