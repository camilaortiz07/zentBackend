package com.example.Zent.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Zent.modelos.ComercioUno;
import com.example.Zent.service.ComercioServicios;

@RestController
@RequestMapping("/apizent/v1/comercios")
public class ControladorComercio {

    @Autowired
    ComercioServicios servicio;

    //funcion controladora para guardar un comercio
    @PostMapping
    public ResponseEntity<?> controladorGuardar(@RequestBody ComercioUno datos) {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.guardarComercio(datos));
    }

    //funcion controladora para listar todos los comercios
    @GetMapping
    public ResponseEntity<?> controladorListar() {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.listar_Comercios());
    }

    //funcion controladora para modificar un comercio
    @PutMapping("/{id}")
    public ResponseEntity<?> controladorModificar(@PathVariable Integer id, @RequestBody ComercioUno datos) {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.modificar_comercio(id, datos));
    }

    //funcion controladora para eliminar un comercio
    @DeleteMapping("/{id}")
    public ResponseEntity<?> controladorEliminar(@PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.eliminar_comercio(id));
    }

    //funcion controladora para buscar un comercio por id
    @GetMapping("/{id}")
    public ResponseEntity<?> controladorBuscarPorId(@PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.buscar_comercio_por_id(id));
    }
}
