package com.taller.videojuegos.repository;

import com.taller.videojuegos.entity.Desarrolladora;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DesarrolladoraRepository extends JpaRepository<Desarrolladora, Long> {
}