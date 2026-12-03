package com.demo.inventariApp.application.port.in;

import java.util.List;

import com.demo.inventariApp.domain.model.DetalleVenta;

public interface DetalleVentaInputPort {

    List<DetalleVenta> getDetalleVentaById(Long id);
    
}
