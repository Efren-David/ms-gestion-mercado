package com.ms.gestion_mercado.sucursal.service.impl;

import com.ms.gestion_mercado.sucursal.dto.SucursalResponse;
import com.ms.gestion_mercado.sucursal.dto.SucursalRequest;
import com.ms.gestion_mercado.sucursal.entity.SucursalEntity;
import com.ms.gestion_mercado.exception.NotFoundException;
import com.ms.gestion_mercado.sucursal.mapper.SucursalMapper;
import com.ms.gestion_mercado.sucursal.repository.SucursalRepository;
import com.ms.gestion_mercado.sucursal.service.ISucursalService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SucursalServiceImpl implements ISucursalService {


    private SucursalRepository repo;

    public SucursalServiceImpl(SucursalRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<SucursalResponse> traerSucursales() {
        return repo.findAll()
                .stream()
                .map(SucursalMapper::toDTO)
                .toList();
    }

    @Override
    public SucursalResponse crearSucursal(SucursalRequest request) {
        SucursalEntity suc = SucursalEntity.builder()
                .nombre(request.getNombre())
                .direccion(request.getDireccion())
                .build();

        return SucursalMapper.toDTO(repo.save(suc));
    }


    @Override
    public SucursalResponse actualizarSucursal(Long id, SucursalRequest sucursalDto) {
        SucursalEntity suc = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Sucursal no encontrada"));

        suc.setNombre(sucursalDto.getNombre());
        suc.setDireccion(sucursalDto.getDireccion());

        return SucursalMapper.toDTO(repo.save(suc));
    }

    @Override
    public void eliminarSucursal(Long id) {
        if (!repo.existsById(id))
            throw new NotFoundException("Sucursal no encontrada");

        repo.deleteById(id);
    }
}
