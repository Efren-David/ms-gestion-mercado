package com.ms.gestion_mercado.venta.service.impl;

import com.ms.gestion_mercado.venta.dto.DetalleVentaDTO;
import com.ms.gestion_mercado.venta.dto.VentaRequest;
import com.ms.gestion_mercado.venta.dto.response.VentaResponse;
import com.ms.gestion_mercado.venta.entity.DetalleVentaEntity;
import com.ms.gestion_mercado.producto.entity.ProductoEntity;
import com.ms.gestion_mercado.sucursal.entity.SucursalEntity;
import com.ms.gestion_mercado.venta.entity.VentaEntity;
import com.ms.gestion_mercado.exception.NotFoundException;
import com.ms.gestion_mercado.venta.mapper.VentaMapper;
import com.ms.gestion_mercado.producto.repository.ProductoRepository;
import com.ms.gestion_mercado.sucursal.repository.SucursalRepository;
import com.ms.gestion_mercado.venta.repository.VentaRepository;
import com.ms.gestion_mercado.venta.service.IVentaService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class VentaServiceImpl implements IVentaService {

    private VentaRepository ventaRepo;

    private ProductoRepository productoRepo;

    private SucursalRepository sucursalRepo;

    public VentaServiceImpl(VentaRepository ventaRepo, ProductoRepository productoRepo, SucursalRepository sucursalRepo) {
        this.ventaRepo = ventaRepo;
        this.productoRepo = productoRepo;
        this.sucursalRepo = sucursalRepo;
    }

    @Override
    public List<VentaResponse> traerVentas() {

        List<VentaEntity> ventas = ventaRepo.findAll();
        List<VentaResponse> ventasDto = new ArrayList<>();

        VentaResponse dto;
        for (VentaEntity v : ventas) {
            dto = VentaMapper.toDTO(v);
            ventasDto.add(dto);
        }

        return ventasDto;
    }

    @Override
    public VentaResponse crearVenta(VentaRequest request) {

        //Validaciones
        if (request == null) throw new RuntimeException("VentaDTO es null");
        if (request.getIdSucursal() == null) throw new RuntimeException("Debe indicar la sucursal");
        if (request.getDetalle() == null || request.getDetalle().isEmpty())
            throw new RuntimeException("Debe incluir al menos un producto");

        //Buscar la sucursal
        SucursalEntity suc = sucursalRepo.findById(request.getIdSucursal()).orElse(null);
        if (suc == null) {
            throw new NotFoundException("Sucursal no encontrada");
        }

        //Crear la venta
        VentaEntity vent = new VentaEntity();
        vent.setFecha(request.getFecha());
        vent.setEstado(request.getEstado());
        vent.setSucursal(suc);
        vent.setTotal(request.getTotal());

        // La lista de detalles
        // --> Acá están los productos
        List<DetalleVentaEntity> detalles = new ArrayList<>();
        Double totalCalculado = 0.0;

        for (DetalleVentaDTO detDTO : request.getDetalle()) {
            // Buscar producto por id (tu detDTO usa id como id de producto)
            ProductoEntity p = productoRepo.findByNombre(detDTO.getNombreProd()).orElse(null);
            if (p == null) {
                throw new RuntimeException("Producto no encontrado: " + detDTO.getNombreProd());
            }

            //Crear detalle
            DetalleVentaEntity detalleVent = new DetalleVentaEntity();
            detalleVent.setProd(p);
            detalleVent.setPrecio(detDTO.getPrecio());
            detalleVent.setCantProd(detDTO.getCantProd());
            detalleVent.setVenta(vent);

            detalles.add(detalleVent);
            totalCalculado = totalCalculado + (detDTO.getPrecio() * detDTO.getCantProd());

        }
        //Seteamos la lista de detalle Venta
        vent.setDetalle(detalles);

        //guardamos en la BD
        vent = ventaRepo.save(vent);

        //Mapeo de salida
        VentaResponse ventaSalida = VentaMapper.toDTO(vent);

        return ventaSalida;
    }

    @Override
    public VentaResponse actualizarVenta(Long id, VentaRequest request) {
        //buscar si la venta existe para actualizarla
        VentaEntity v = ventaRepo.findById(id).orElse(null);
        if (v == null) throw new RuntimeException("Venta no encontrada");

        if (request.getFecha() != null) {
            v.setFecha(request.getFecha());
        }
        if (request.getEstado() != null) {
            v.setEstado(request.getEstado());
        }

        if (request.getTotal() != null) {
            v.setTotal(request.getTotal());
        }

        if (request.getIdSucursal() != null) {
            SucursalEntity suc = sucursalRepo.findById(request.getIdSucursal()).orElse(null);
            if (suc == null) throw new NotFoundException("Sucursal no encontrada");
            v.setSucursal(suc);
        }
        ventaRepo.save(v);

        VentaResponse ventaSalida = VentaMapper.toDTO(v);

        return ventaSalida;
    }

    @Override
    public void eliminarVenta(Long id) {

        VentaEntity v = ventaRepo.findById(id).orElse(null);
        if (v == null) throw new RuntimeException("Venta no encontrada");
        ventaRepo.delete(v);

    }
}