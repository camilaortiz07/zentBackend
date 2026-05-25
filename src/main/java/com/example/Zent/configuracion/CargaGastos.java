package com.example.Zent.configuracion;

import com.example.Zent.modelos.Categoria;
import com.example.Zent.modelos.ComercioUno;
import com.example.Zent.modelos.Gasto;
import com.example.Zent.modelos.MedioDePago;
import com.example.Zent.modelos.Usuario;
import com.example.Zent.repository.ICategoriaRepo;
import com.example.Zent.repository.IComercioRepositorio;
import com.example.Zent.repository.IGastoRepositorio;
import com.example.Zent.repository.IMedioDePagoRepository;
import com.example.Zent.repository.IUsuarioRepositorio;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@Order(5)
public class CargaGastos implements CommandLineRunner {

    private final IGastoRepositorio gastoRepositorio;
    private final ICategoriaRepo categoriaRepositorio;
    private final IMedioDePagoRepository medioDePagoRepositorio;
    private final IComercioRepositorio comercioRepositorio;
    private final IUsuarioRepositorio usuarioRepositorio;

    public CargaGastos(
            IGastoRepositorio gastoRepositorio,
            ICategoriaRepo categoriaRepositorio,
            IMedioDePagoRepository medioDePagoRepositorio,
            IComercioRepositorio comercioRepositorio,
            IUsuarioRepositorio usuarioRepositorio) {
        this.gastoRepositorio      = gastoRepositorio;
        this.categoriaRepositorio  = categoriaRepositorio;
        this.medioDePagoRepositorio = medioDePagoRepositorio;
        this.comercioRepositorio   = comercioRepositorio;
        this.usuarioRepositorio    = usuarioRepositorio;
    }

    @Override
    public void run(String... args) {
        List<Categoria>  categorias = categoriaRepositorio.findAll();
        List<MedioDePago> medios    = medioDePagoRepositorio.findAll();
        List<ComercioUno> comercios = comercioRepositorio.findAll();
        List<Usuario>    usuarios   = usuarioRepositorio.findAll();

        // Si alguna lista está vacía no se puede crear el gasto (FK obligatorias)
        if (categorias.isEmpty() || medios.isEmpty() || comercios.isEmpty() || usuarios.isEmpty()) return;

        // Categorías: 0=Alimentos, 1=Transporte, 2=Educación, 3=Salud, 4=Entretenimiento
        Categoria alimentos      = categorias.get(0);
        Categoria transporte     = categorias.get(1);
        Categoria educacion      = categorias.get(2);
        Categoria salud          = categorias.get(3);
        Categoria entretenimiento = categorias.get(4);

        // Medios: 0=Efectivo, 1=Visa Débito, 2=Mastercard Crédito, 3=American Express, 4=Bancolombia, 5=Nequi
        MedioDePago efectivo    = medios.get(0);
        MedioDePago visaDebito  = medios.get(1);
        MedioDePago mastercard  = medios.get(2);
        MedioDePago amex        = medios.get(3);
        MedioDePago bancolombia = medios.get(4);
        MedioDePago nequi       = medios.get(5);

        // Comercios: 0=Éxito, 1=McDonald's, 2=Falabella, 3=Rappi, 4=Netflix
        ComercioUno exito      = comercios.get(0);
        ComercioUno mcdonalds  = comercios.get(1);
        ComercioUno falabella  = comercios.get(2);
        ComercioUno rappi      = comercios.get(3);
        ComercioUno netflix    = comercios.get(4);

        // Usuario principal
        Usuario usuario = usuarios.get(0);

        LocalDate hoy = LocalDate.now();

        // Constructor: Gasto(descripcion, fechaRegistro, valor, imagen, categoria, establecimiento, medioPago, notas, usuario, comercio)
        gastoRepositorio.saveAll(List.of(

            new Gasto("Mercado semanal",          hoy.minusDays(1),  95000.0,  null, alimentos,       "Supermercado Éxito",    efectivo,    null,                        usuario, exito),
            new Gasto("Almuerzo McDonald's",       hoy.minusDays(2),  32000.0,  null, alimentos,       "McDonald's Centro",     visaDebito,  "Con postre",                usuario, mcdonalds),
            new Gasto("Domicilio Rappi",           hoy.minusDays(3),  28500.0,  null, alimentos,       "App Rappi",             mastercard,  "Cena a domicilio",          usuario, rappi),
            new Gasto("Compra supermercado",       hoy.minusDays(5),  112000.0, null, alimentos,       "Éxito Laureles",        visaDebito,  "Compra quincenal",          usuario, exito),

            new Gasto("Recarga tarjeta metro",     hoy.minusDays(1),  10000.0,  null, transporte,      "Estación Metro",        nequi,       null,                        usuario, rappi),
            new Gasto("Uber al trabajo",           hoy.minusDays(4),  18500.0,  null, transporte,      "App Uber",              amex,        "Viaje ida y vuelta",        usuario, rappi),
            new Gasto("Taxi aeropuerto",           hoy.minusDays(7),  45000.0,  null, transporte,      "Taxi informal",         efectivo,    null,                        usuario, rappi),

            new Gasto("Curso online de diseño",    hoy.minusDays(2),  189000.0, null, educacion,       "Plataforma Coursera",   amex,        "Suscripción mensual",       usuario, netflix),
            new Gasto("Libros universitarios",     hoy.minusDays(6),  76000.0,  null, educacion,       "Librería Latinoamérica",efectivo,    null,                        usuario, falabella),

            new Gasto("Consulta médica",           hoy.minusDays(3),  55000.0,  null, salud,           "Clínica Medellín",      bancolombia, "Medicina general",          usuario, exito),
            new Gasto("Medicamentos farmacia",     hoy.minusDays(5),  38000.0,  null, salud,           "Farmacia Cruz Verde",   efectivo,    null,                        usuario, exito),

            new Gasto("Suscripción Netflix",       hoy.minusDays(1),  22900.0,  null, entretenimiento, "App Netflix",           mastercard,  "Plan estándar",             usuario, netflix),
            new Gasto("Ropa en Falabella",         hoy.minusDays(4),  145000.0, null, entretenimiento, "Falabella El Tesoro",   mastercard,  "Camisa y pantalón",         usuario, falabella),
            new Gasto("Cine con amigos",           hoy.minusDays(8),  42000.0,  null, entretenimiento, "Cinemark Santafé",      visaDebito,  "2 entradas + crispetas",    usuario, netflix)
        ));
    }
}
