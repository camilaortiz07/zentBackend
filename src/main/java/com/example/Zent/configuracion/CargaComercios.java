package com.example.Zent.configuracion;

import com.example.Zent.modelos.ComercioUno;
import com.example.Zent.modelos.utils.TipoDeCiudad;
import com.example.Zent.modelos.utils.TipoDeEstado;
import com.example.Zent.modelos.utils.TipoDeRegimenTributario;
import com.example.Zent.repository.IComercioRepositorio;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@Order(3)
public class CargaComercios implements CommandLineRunner {

    private final IComercioRepositorio comercioRepositorio;

    public CargaComercios(IComercioRepositorio comercioRepositorio) {
        this.comercioRepositorio = comercioRepositorio;
    }

    @Override
    public void run(String... args) {
        LocalDate hoy = LocalDate.now();

        comercioRepositorio.saveAll(List.of(
            new ComercioUno(null, "900111001-1", "Éxito",      "Supermercado",    "3001234567", "Calle 80 #10-20",        TipoDeCiudad.Medellin, hoy, TipoDeEstado.Activo,   TipoDeRegimenTributario.Regimen_ordinario, null),
            new ComercioUno(null, "900222002-2", "McDonald's", "Restaurante",     "3009876543", "Carrera 43 #5-60",       TipoDeCiudad.Medellin, hoy, TipoDeEstado.Activo,   TipoDeRegimenTributario.Regimen_ordinario, null),
            new ComercioUno(null, "900333003-3", "Falabella",  "Retail",          "3001112222", "CC El Tesoro Local 215", TipoDeCiudad.Medellin, hoy, TipoDeEstado.Activo,   TipoDeRegimenTributario.Regimen_ordinario, null),
            new ComercioUno(null, "900444004-4", "Rappi",      "Domicilios",      "3004445555", "Virtual",                TipoDeCiudad.Bogota,   hoy, TipoDeEstado.Activo,   TipoDeRegimenTributario.Regimen_simple,    null),
            new ComercioUno(null, "900555005-5", "Netflix",    "Entretenimiento", "3007778888", "Virtual",                TipoDeCiudad.Bogota,   hoy, TipoDeEstado.Inactivo, TipoDeRegimenTributario.Regimen_Especial,  null)
        ));
    }
}
