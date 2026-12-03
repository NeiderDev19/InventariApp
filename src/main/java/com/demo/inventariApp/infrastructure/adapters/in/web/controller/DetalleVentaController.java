package com.demo.inventariApp.infrastructure.adapters.in.web.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.inventariApp.application.port.in.DetalleVentaInputPort;
import com.demo.inventariApp.domain.model.DetalleVenta;
import com.demo.inventariApp.infrastructure.mapper.DetalleVentaMapper;

import lombok.AllArgsConstructor;

@RestController 
@AllArgsConstructor
@RequestMapping("/api/detalle/venta")
public class DetalleVentaController {

    private final DetalleVentaInputPort detalleVentaService;

    private final DetalleVentaMapper mapper;

    @GetMapping("/{id}")
    public ResponseEntity<List<DetalleVenta>> getDetalleVentaById(@PathVariable Long id) {
        List<DetalleVenta> detalleVenta = detalleVentaService.getDetalleVentaById(id);
        return ResponseEntity.ok(detalleVenta);
    }

    

}
