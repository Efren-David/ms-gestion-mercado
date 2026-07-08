package com.ms.gestion_mercado.producto.service.impl;

import com.ms.gestion_mercado.producto.dto.ProductoRequest;
import com.ms.gestion_mercado.producto.dto.ProductoResponse;
import com.ms.gestion_mercado.producto.entity.ProductoEntity;
import com.ms.gestion_mercado.exception.NotFoundException;
import com.ms.gestion_mercado.producto.mapper.ProductoMapper;
import com.ms.gestion_mercado.producto.repository.ProductoRepository;
import com.ms.gestion_mercado.producto.service.IProductoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoServiceImpl implements IProductoService {

    private final ProductoRepository productoRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    public List<ProductoResponse> traerProductos() {
        return productoRepository.findAll().stream().map(ProductoMapper::toDTO).toList();
    }

    @Override
    public ProductoResponse crearProducto(ProductoRequest request) {
        ProductoEntity prod = ProductoMapper.toEntity(request);
        return ProductoMapper.toDTO(productoRepository.save(prod));
    }

    @Override
    public ProductoResponse actualizarProducto(Long id, ProductoRequest request) {

        //vamos a buscar si existe ese producto
        ProductoEntity prod = productoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Producto no encontrado"));

        ProductoMapper.updateEntity(request, prod);

        return ProductoMapper.toDTO(productoRepository.save(prod));

    }

    @Override
    public void eliminarProducto(Long id) {
        if (!productoRepository.existsById(id)) {
            throw new NotFoundException("Producto no encontrado para eliminar");
        }

        productoRepository.deleteById(id);
    }
}
