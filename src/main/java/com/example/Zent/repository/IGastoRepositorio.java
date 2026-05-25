package com.example.Zent.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.Zent.modelos.Gasto;


public interface IGastoRepositorio extends JpaRepository<Gasto, Integer> {
    List<Gasto> findByValor(Double valor);
    List<Gasto> findByFechaRegistro(LocalDate fechaRegistro);

    //consulta para estadísticas: total y cantidad de gastos por categoría
    @Query("SELECT g.categoria.nombre, COUNT(g), SUM(g.valor) FROM Gasto g WHERE g.categoria IS NOT NULL GROUP BY g.categoria.nombre")
    List<Object[]> gastosPorCategoria();
}
