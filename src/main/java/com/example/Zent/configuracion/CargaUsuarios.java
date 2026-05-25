package com.example.Zent.configuracion;

import java.time.LocalDate;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.example.Zent.modelos.Usuario;
import com.example.Zent.modelos.utils.TipoDeEstado;
import com.example.Zent.modelos.utils.TipoDocumento;
import com.example.Zent.repository.IUsuarioRepositorio;

@Component
@Order(4)
public class CargaUsuarios implements CommandLineRunner {

    private final IUsuarioRepositorio usuarioRepositorio;

    public CargaUsuarios(IUsuarioRepositorio usuarioRepositorio) {
        this.usuarioRepositorio = usuarioRepositorio;
    }

    @Override
    public void run(String... args) {
        LocalDate hoy = LocalDate.now();

        usuarioRepositorio.saveAll(List.of(
            new Usuario(
                "ana.garcia@zent.co",
                "ana1234",
                "1001234567",
                28,
                TipoDeEstado.Activo,
                LocalDate.of(1996, 3, 15),
                hoy,
                "Ana García López",
                "3001234567",
                TipoDocumento.Cedula
            ),
            new Usuario(
                "carlos.martinez@zent.co",
                "carlos1234",
                "1009876543",
                34,
                TipoDeEstado.Activo,
                LocalDate.of(1990, 7, 22),
                hoy,
                "Carlos Martínez Pérez",
                "3109876543",
                TipoDocumento.Cedula
            ),
            new Usuario(
                "laura.rodriguez@zent.co",
                "laura1234",
                "PS987654",
                25,
                TipoDeEstado.Activo,
                LocalDate.of(1999, 11, 5),
                hoy,
                "Laura Rodríguez Vargas",
                "3204567890",
                TipoDocumento.Pasaporte
            ),
            new Usuario(
                "miguel.torres@zent.co",
                "miguel1234",
                "1005556677",
                41,
                TipoDeEstado.Inactivo,
                LocalDate.of(1983, 1, 30),
                hoy,
                "Miguel Torres Herrera",
                "3156667788",
                TipoDocumento.Cedula
            ),
            new Usuario(
                "sofia.lopez@zent.co",
                "sofia1234",
                "TI2010123456",
                17,
                TipoDeEstado.Activo,
                LocalDate.of(2007, 6, 18),
                hoy,
                "Sofía López Ramírez",
                "3008889900",
                TipoDocumento.Tarjeta_identidad
            ),
            new Usuario(
                "admin@zent.co",
                "admin1234",
                "CC0000000",
                27,
                TipoDeEstado.Activo,
                LocalDate.of(2007, 6, 18),
                hoy,
                "Administrador Zent",
                "3002020202",
                TipoDocumento.Cedula
            )
        ));
    }
}
