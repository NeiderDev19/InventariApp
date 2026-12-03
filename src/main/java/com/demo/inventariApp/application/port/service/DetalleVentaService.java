package com.demo.inventariApp.application.port.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.demo.inventariApp.application.port.in.DetalleVentaInputPort;
import com.demo.inventariApp.application.port.out.DetalleVentaRepositoryPort;
import com.demo.inventariApp.domain.model.DetalleVenta;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class DetalleVentaService implements DetalleVentaInputPort {

    private final DetalleVentaRepositoryPort detalleVentaRepositoryPort;


    @Override
    public List<DetalleVenta> getDetalleVentaById(Long id) {
        return detalleVentaRepositoryPort.findByVenta(id);
    }
    
}
