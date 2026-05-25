package com.example.Zent.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.Zent.modelos.Gasto;
import com.example.Zent.repository.IGastoRepositorio;

@Service
public class GastosServicios {
    @Autowired
    private IGastoRepositorio gastoRepositorio;

    //funcion para guardar un gasto
    public Gasto guardarGasto(Gasto datosGasto) {
        if (datosGasto == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Apreciado usuario, el gasto no puede ser vacío");
        }
        if (datosGasto.getValor() == null || datosGasto.getValor() <= 500) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Apreciado usuario, el gasto debe ser superior a 500 pesos colombianos");
        }
        if (datosGasto.getDescripcion() == null || datosGasto.getDescripcion().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Apreciado usuario, la descripción del gasto no puede estar vacía");
        }
        if (datosGasto.getFechaRegistro() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Apreciado usuario, la fecha de registro del gasto es obligatoria");
        }
        Gasto guardado = gastoRepositorio.save(datosGasto);
        return gastoRepositorio.findById(guardado.getId()).orElse(guardado);
    }

    //funcion para buscar un gasto por id
    public Gasto buscarGastoPorId(Integer id) {
        return gastoRepositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Gasto no encontrado"));
    }

    //funcion para listar todos los gastos
    public List<Gasto> listar_gastos() {
        return gastoRepositorio.findAll();
    }

    //funcion para modificar un gasto
    public Gasto modificarGasto(Integer id, Gasto datosNuevos) {
        Optional<Gasto> gasto_que_busco = gastoRepositorio.findById(id);
        if (gasto_que_busco.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Gasto no encontrado");
        } else {
            Gasto gasto_encontrado = gasto_que_busco.get();
            //modificamos todos los campos enviados
            gasto_encontrado.setDescripcion(datosNuevos.getDescripcion());
            gasto_encontrado.setValor(datosNuevos.getValor());
            gasto_encontrado.setFechaRegistro(datosNuevos.getFechaRegistro());
            gasto_encontrado.setCategoria(datosNuevos.getCategoria());
            gasto_encontrado.setComercio(datosNuevos.getComercio());
            gasto_encontrado.setMedioPago(datosNuevos.getMedioPago());
            gasto_encontrado.setNotas(datosNuevos.getNotas());
            gasto_encontrado.setImagen(datosNuevos.getImagen());
            gasto_encontrado.setEstablecimiento(datosNuevos.getEstablecimiento());
            return gastoRepositorio.save(gasto_encontrado);
        }
    }

    //funcion para eliminar un gasto por id
    public boolean eliminarGasto(Integer id) {
        Optional<Gasto> gasto_que_busco = gastoRepositorio.findById(id);
        if (gasto_que_busco.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Gasto no encontrado");
        } else {
            gastoRepositorio.deleteById(id);
            return true;
        }
    }

    //funcion para obtener estadísticas de gastos por categoría
    public List<Map<String, Object>> gastosPorCategoria() {
        List<Object[]> resultados = gastoRepositorio.gastosPorCategoria();
        List<Map<String, Object>> respuesta = new ArrayList<>();
        for (Object[] fila : resultados) {
            Map<String, Object> item = new HashMap<>();
            item.put("categoria", fila[0]);
            item.put("cantidad", fila[1]);
            item.put("total", fila[2]);
            respuesta.add(item);
        }
        return respuesta;
    }
}
