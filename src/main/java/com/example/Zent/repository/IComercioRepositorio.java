package com.example.Zent.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Zent.modelos.ComercioUno;
import com.example.Zent.modelos.utils.TipoDeCiudad;
import com.example.Zent.modelos.utils.TipoDeEstado;

public interface IComercioRepositorio extends JpaRepository<ComercioUno, Integer> {
    //buscar por nombre
    List<ComercioUno> findByNombre(String nombre);
    List<ComercioUno> findByNit(String nit);
    List<ComercioUno> findByActividad(String actividad);
    List<ComercioUno> findByCiudad(TipoDeCiudad ciudad);
    List<ComercioUno> findByEstado(TipoDeEstado estado);
}
