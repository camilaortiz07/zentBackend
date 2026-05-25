package com.example.Zent.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.Zent.modelos.ComercioUno;
import com.example.Zent.repository.IComercioRepositorio;

@Service
public class ComercioServicios {

    @Autowired
    private IComercioRepositorio comercioRepositorio;

    //funcion para guardar un comercio
    public ComercioUno guardarComercio(ComercioUno datosComercio) {
        if (datosComercio.getNit() == null || datosComercio.getNit().isEmpty() || datosComercio.getNit().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Apreciado usuario, el nit del comercio es obligatorio");
        }
        if (datosComercio.getNit().length() < 6) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Apreciado usuario, el nit del comercio debe tener mas de 6 caracteres");
        }
        if (datosComercio.getNombre() == null || datosComercio.getNombre().isEmpty() || datosComercio.getNombre().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Apreciado usuario, el nombre del comercio es obligatorio");
        }
        if (datosComercio.getActividad() == null || datosComercio.getActividad().isEmpty() || datosComercio.getActividad().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Apreciado usuario, la actividad del comercio es obligatoria");
        }
        if (datosComercio.getCiudad() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Apreciado usuario, la ciudad del comercio es obligatoria");
        }
        if (datosComercio.getEstado() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Apreciado usuario, el estado del comercio es obligatorio");
        }
        return comercioRepositorio.save(datosComercio);
    }

    //funcion para listar todos los comercios
    public List<ComercioUno> listar_Comercios() {
        return comercioRepositorio.findAll();
    }

    //funcion para modificar un comercio
    public ComercioUno modificar_comercio(Integer id, ComercioUno datosNuevos) {
        Optional<ComercioUno> comercio_que_busco = comercioRepositorio.findById(id);
        if (comercio_que_busco.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Comercio no encontrado");
        } else {
            ComercioUno comercio_encontrado = comercio_que_busco.get();
            comercio_encontrado.setNombre(datosNuevos.getNombre());
            comercio_encontrado.setNit(datosNuevos.getNit());
            comercio_encontrado.setActividad(datosNuevos.getActividad());
            comercio_encontrado.setContacto(datosNuevos.getContacto());
            comercio_encontrado.setDireccion(datosNuevos.getDireccion());
            comercio_encontrado.setCiudad(datosNuevos.getCiudad());
            comercio_encontrado.setEstado(datosNuevos.getEstado());
            comercio_encontrado.setRegimenTributario(datosNuevos.getRegimenTributario());
            return comercioRepositorio.save(comercio_encontrado);
        }
    }

    //funcion para eliminar un comercio por id
    public boolean eliminar_comercio(Integer id) {
        Optional<ComercioUno> comercio_que_busco = comercioRepositorio.findById(id);
        if (comercio_que_busco.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Comercio no encontrado");
        } else {
            comercioRepositorio.deleteById(id);
            return true;
        }
    }

    //funcion para buscar un comercio por id
    public ComercioUno buscar_comercio_por_id(Integer id) {
        Optional<ComercioUno> comercio_que_busco = comercioRepositorio.findById(id);
        if (comercio_que_busco.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Comercio no encontrado");
        } else {
            return comercio_que_busco.get();
        }
    }
}
