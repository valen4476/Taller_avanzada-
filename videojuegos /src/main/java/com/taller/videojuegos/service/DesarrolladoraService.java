package com.taller.videojuegos.service;

import com.taller.videojuegos.entity.Desarrolladora;
import com.taller.videojuegos.repository.DesarrolladoraRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DesarrolladoraService {

    private final DesarrolladoraRepository desarrolladoraRepository;

    public DesarrolladoraService(DesarrolladoraRepository desarrolladoraRepository) {
        this.desarrolladoraRepository = desarrolladoraRepository;
    }

    public List<Desarrolladora> listarTodas() {
        return desarrolladoraRepository.findAll();
    }

    public Desarrolladora crear(Desarrolladora desarrolladora) {
        return desarrolladoraRepository.save(desarrolladora);
    }
}