package com.taller.videojuegos.repository;

import com.taller.videojuegos.entity.Videojuego;
import com.taller.videojuegos.enums.Genero;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VideojuegoRepository extends JpaRepository<Videojuego, Long> {

    // Derived Query: por género
    List<Videojuego> findByGenero(Genero genero);

    // Derived Query: por título (ignorando mayúsculas)
    List<Videojuego> findByTituloContainingIgnoreCase(String titulo);

    // JPQL: por rango de precio
    @Query("SELECT v FROM Videojuego v WHERE v.precio BETWEEN :min AND :max")
    List<Videojuego> findByRangoPrecio(@Param("min") Double min, @Param("max") Double max);

    // SQL Nativa: últimos 5 registrados
    @Query(value = "SELECT * FROM videojuegos ORDER BY fecha_creacion DESC LIMIT 5", nativeQuery = true)
    List<Videojuego> findUltimos5();
}