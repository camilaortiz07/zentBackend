package com.example.Zent.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.Zent.modelos.MedioDePago;
import com.example.Zent.repository.IMedioDePagoRepository;

@Service
public class MedioDePagoService {

    @Autowired
    private IMedioDePagoRepository medioDePagoRepositorio;

    //funcion para guardar un medio de pago
    public MedioDePago guardarMedioDePago(MedioDePago pago) {
        if (pago == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Apreciado usuario los datos de pagos son obligatorio");
        }
        if (pago.getNombre() == null || pago.getNombre().isEmpty() || pago.getNombre().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Apreciado usuario, el nombre es obligatorio");
        }
        if (pago.getFranquicia() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Apreciado usuario, la franquicia del medio de pago es obligatoria");
        }
        return medioDePagoRepositorio.save(pago);
    }

    //funcion para listar todos los medios de pago
    public List<MedioDePago> listar_MedioDePago() {
        return medioDePagoRepositorio.findAll();
    }

    //funcion para modificar un medio de pago
    public MedioDePago modificar_medio_pago(Integer id, MedioDePago datosNuevos) {
        Optional<MedioDePago> medio_que_busco = medioDePagoRepositorio.findById(id);
        if (medio_que_busco.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Medio de pago no encontrado");
        } else {
            MedioDePago medio_encontrado = medio_que_busco.get();
            medio_encontrado.setNombre(datosNuevos.getNombre());
            medio_encontrado.setFranquicia(datosNuevos.getFranquicia());
            medio_encontrado.setEstado(datosNuevos.getEstado());
            return medioDePagoRepositorio.save(medio_encontrado);
        }
    }

    //funcion para eliminar un medio de pago por id
    public boolean eliminar_medio_pago(Integer id) {
        Optional<MedioDePago> medio_que_busco = medioDePagoRepositorio.findById(id);
        if (medio_que_busco.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Medio de pago no encontrado");
        } else {
            medioDePagoRepositorio.deleteById(id);
            return true;
        }
    }

    //funcion para buscar un medio de pago por id
    public MedioDePago buscar_medio_pago_por_id(Integer id) {
        Optional<MedioDePago> medio_que_busco = medioDePagoRepositorio.findById(id);
        if (medio_que_busco.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Medio de pago no encontrado");
        } else {
            return medio_que_busco.get();
        }
    }
}
