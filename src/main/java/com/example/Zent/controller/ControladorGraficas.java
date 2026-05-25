package com.example.Zent.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Zent.service.GraficasServicios;

@RestController
@RequestMapping("/graficas")
public class ControladorGraficas {

    @Autowired
    private GraficasServicios graficasServicios;

    // GET /graficas/datos
    // Python llama a este endpoint para obtener los gastos agrupados y generar las imágenes
    @GetMapping("/datos")
    public ResponseEntity<Map<String, Object>> obtenerDatos() {
        return ResponseEntity.ok(graficasServicios.obtenerDatos());
    }
}
