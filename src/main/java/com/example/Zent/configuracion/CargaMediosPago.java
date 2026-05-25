package com.example.Zent.configuracion;

import com.example.Zent.modelos.MedioDePago;
import com.example.Zent.modelos.utils.TipoFranquicia;
import com.example.Zent.repository.IMedioDePagoRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Order(2)
public class CargaMediosPago implements CommandLineRunner {

    private final IMedioDePagoRepository medioDePagoRepositorio;

    public CargaMediosPago(IMedioDePagoRepository medioDePagoRepositorio) {
        this.medioDePagoRepositorio = medioDePagoRepositorio;
    }

    @Override
    public void run(String... args) {
        medioDePagoRepositorio.saveAll(List.of(
            new MedioDePago(null, "Efectivo",          TipoFranquicia.EFECTIVO,          true),
            new MedioDePago(null, "Visa Débito",        TipoFranquicia.VISA,              true),
            new MedioDePago(null, "Mastercard Crédito", TipoFranquicia.MASTERCARD,        true),
            new MedioDePago(null, "American Express",   TipoFranquicia.AMERICAN_EXPRESS,  true),
            new MedioDePago(null, "Bancolombia",        TipoFranquicia.BANCOLOMBIA,       true),
            new MedioDePago(null, "Nequi",              TipoFranquicia.NEQUI,             true)
        ));
    }
}
