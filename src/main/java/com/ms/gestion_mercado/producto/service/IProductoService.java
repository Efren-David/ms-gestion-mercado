package com.ms.gestion_mercado.producto.service;

import com.ms.gestion_mercado.producto.dto.ProductoRequest;
import com.ms.gestion_mercado.producto.dto.ProductoResponse;

import java.util.List;

public interface IProductoService {

    List<ProductoResponse> traerProductos();

    ProductoResponse crearProducto(ProductoRequest request);

    ProductoResponse actualizarProducto(Long id, ProductoRequest request);

    void eliminarProducto(Long id);


}