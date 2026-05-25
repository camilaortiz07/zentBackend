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

import com.example.Zent.modelos.MedioDePago;
import com.example.Zent.service.MedioDePagoService;

@RestController
@RequestMapping("/apizent/v1/medioDePago")
public class ControladorMedioDePago {

    @Autowired
    MedioDePagoService medioDePago;

    //funcion controladora para guardar un medio de pago
    @PostMapping
    public ResponseEntity<?> controladorGuardar(@RequestBody MedioDePago datos) {
        return ResponseEntity.status(HttpStatus.OK).body(medioDePago.guardarMedioDePago(datos));
    }

    //funcion controladora para listar todos los medios de pago
    @GetMapping
    public ResponseEntity<?> controladorListar() {
        return ResponseEntity.status(HttpStatus.OK).body(medioDePago.listar_MedioDePago());
    }

    //funcion controladora para modificar un medio de pago
    @PutMapping("/{id}")
    public ResponseEntity<?> controladorModificar(@PathVariable Integer id, @RequestBody MedioDePago datos) {
        return ResponseEntity.status(HttpStatus.OK).body(medioDePago.modificar_medio_pago(id, datos));
    }

    //funcion controladora para eliminar un medio de pago
    @DeleteMapping("/{id}")
    public ResponseEntity<?> controladorEliminar(@PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.OK).body(medioDePago.eliminar_medio_pago(id));
    }

    //funcion controladora para buscar un medio de pago por id
    @GetMapping("/{id}")
    public ResponseEntity<?> controladorBuscarPorId(@PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.OK).body(medioDePago.buscar_medio_pago_por_id(id));
    }
}
