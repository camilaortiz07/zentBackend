package com.example.Zent.configuracion;

import com.example.Zent.modelos.Categoria;
import com.example.Zent.modelos.utils.TipoDeEstado;
import com.example.Zent.repository.ICategoriaRepo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@Order(1)
public class CargaCategorias implements CommandLineRunner {

    private final ICategoriaRepo categoriaRepositorio;

    public CargaCategorias(ICategoriaRepo categoriaRepositorio) {
        this.categoriaRepositorio = categoriaRepositorio;
    }

    @Override
    public void run(String... args) {
        LocalDate hoy = LocalDate.now();

        String[][] datos = {
            {"Alimentos",       "Necesidad básica",  "Gastos en comida y bebida",       "1001", "🍔"},
            {"Transporte",      "Uso frecuente",     "Costos de movilización",           "1002", "🚗"},
            {"Educación",       "Obligatorio",       "Inversión en aprendizaje",         "1003", "📚"},
            {"Salud",           "Prevención",        "Gastos médicos y medicamentos",    "1004", "🏥"},
            {"Entretenimiento", "Ocio",              "Diversión y tiempo libre",         "1005", "🎬"},
        };

        for (String[] d : datos) {
            Categoria c = new Categoria(null, d[0], hoy, "Administrador", d[1], d[2], TipoDeEstado.Activo, hoy, Integer.parseInt(d[3]), null);
            c.setEmoji(d[4]);
            categoriaRepositorio.save(c);
        }
    }
}
