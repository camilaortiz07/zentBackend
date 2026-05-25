package com.example.Zent.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Zent.modelos.Gasto;
import com.example.Zent.repository.IGastoRepositorio;

@Service
public class GraficasServicios {

    @Autowired
    private IGastoRepositorio gastoRepositorio;

    // Devuelve todos los datos agrupados que Python necesita para generar las gráficas
    public Map<String, Object> obtenerDatos() {
        List<Gasto> todos = gastoRepositorio.findAll();

        Map<String, Double> porCategoria = new HashMap<>();
        Map<String, Double> porMedioPago = new HashMap<>();
        Map<String, Double> porDia       = new HashMap<>();
        Map<String, Double> porComercio  = new HashMap<>();

        for (Gasto g : todos) {
            double valor = g.getValor() != null ? g.getValor() : 0;

            // Agrupa por nombre de categoría
            String cat = (g.getCategoria() != null && g.getCategoria().getNombre() != null)
                    ? g.getCategoria().getNombre() : "Sin categoría";
            porCategoria.merge(cat, valor, Double::sum);

            // Agrupa por nombre de medio de pago
            String medio = (g.getMedioPago() != null && g.getMedioPago().getNombre() != null)
                    ? g.getMedioPago().getNombre() : "Otro";
            porMedioPago.merge(medio, valor, Double::sum);

            // Agrupa por fecha (YYYY-MM-DD)
            if (g.getFechaRegistro() != null) {
                porDia.merge(g.getFechaRegistro().toString(), valor, Double::sum);
            }

            // Agrupa por nombre de comercio
            if (g.getComercio() != null && g.getComercio().getNombre() != null) {
                porComercio.merge(g.getComercio().getNombre(), valor, Double::sum);
            }
        }

        // Convierte los mapas a listas ordenadas por total
        List<Map<String, Object>> listaCategorias = convertirMapa(porCategoria, "categoria");
        List<Map<String, Object>> listaMediosPago = convertirMapa(porMedioPago, "medioPago");
        List<Map<String, Object>> listaDias       = convertirMapa(porDia,       "fecha");
        List<Map<String, Object>> listaComercios  = convertirMapa(porComercio,  "comercio");

        listaCategorias.sort((a, b) -> Double.compare((double) b.get("total"), (double) a.get("total")));
        listaMediosPago.sort((a, b) -> Double.compare((double) b.get("total"), (double) a.get("total")));
        listaDias.sort((a, b) -> a.get("fecha").toString().compareTo(b.get("fecha").toString()));
        listaComercios.sort((a, b) -> Double.compare((double) b.get("total"), (double) a.get("total")));

        // Solo los 5 comercios con más gasto
        if (listaComercios.size() > 5) {
            listaComercios = listaComercios.subList(0, 5);
        }

        Map<String, Object> resultado = new HashMap<>();
        resultado.put("porCategoria", listaCategorias);
        resultado.put("porMedioPago", listaMediosPago);
        resultado.put("porDia",       listaDias);
        resultado.put("topComercios", listaComercios);
        resultado.put("totalGastos",  todos.size());

        return resultado;
    }

    private List<Map<String, Object>> convertirMapa(Map<String, Double> mapa, String clave) {
        List<Map<String, Object>> lista = new ArrayList<>();
        for (Map.Entry<String, Double> entrada : mapa.entrySet()) {
            Map<String, Object> item = new HashMap<>();
            item.put(clave, entrada.getKey());
            item.put("total", entrada.getValue());
            lista.add(item);
        }
        return lista;
    }
}
