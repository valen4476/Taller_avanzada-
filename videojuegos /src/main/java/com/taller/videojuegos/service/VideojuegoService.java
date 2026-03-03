package com.taller.videojuegos.service;

import com.taller.videojuegos.entity.Desarrolladora;
import com.taller.videojuegos.entity.Videojuego;
import com.taller.videojuegos.enums.Genero;
import com.taller.videojuegos.exception.ResourceNotFoundException;
import com.taller.videojuegos.repository.DesarrolladoraRepository;
import com.taller.videojuegos.repository.VideojuegoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VideojuegoService {

    private final VideojuegoRepository videojuegoRepository;
    private final DesarrolladoraRepository desarrolladoraRepository;

    public VideojuegoService(VideojuegoRepository videojuegoRepository,
                             DesarrolladoraRepository desarrolladoraRepository) {
        this.videojuegoRepository = videojuegoRepository;
        this.desarrolladoraRepository = desarrolladoraRepository;
    }

    // Calcular IVA a un videojuego
    private Videojuego calcularIva(Videojuego v) {
        v.setPrecioConIva(v.getPrecio() * 1.19);
        return v;
    }

    // Calcular IVA a una lista
    private List<Videojuego> calcularIvaLista(List<Videojuego> lista) {
        lista.forEach(this::calcularIva);
        return lista;
    }

    public List<Videojuego> listarTodos() {
        return calcularIvaLista(videojuegoRepository.findAll());
    }

    public Videojuego obtenerPorId(Long id) {
        Videojuego v = videojuegoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Videojuego no encontrado con id: " + id));
        return calcularIva(v);
    }

    public Videojuego crear(Videojuego videojuego) {
        validar(videojuego);
        return calcularIva(videojuegoRepository.save(videojuego));
    }

    public Videojuego actualizar(Long id, Videojuego datos) {
        Videojuego existente = obtenerPorId(id);
        validar(datos);
        existente.setTitulo(datos.getTitulo());
        existente.setPrecio(datos.getPrecio());
        existente.setCodigoRegistro(datos.getCodigoRegistro());
        existente.setGenero(datos.getGenero());
        existente.setDesarrolladora(datos.getDesarrolladora());
        return calcularIva(videojuegoRepository.save(existente));
    }

    public void eliminar(Long id) {
        obtenerPorId(id); // valida que exista
        videojuegoRepository.deleteById(id);
    }

    public List<Videojuego> buscarPorTitulo(String titulo) {
        return calcularIvaLista(videojuegoRepository.findByTituloContainingIgnoreCase(titulo));
    }

    public List<Videojuego> buscarPorRangoPrecio(Double min, Double max) {
        return calcularIvaLista(videojuegoRepository.findByRangoPrecio(min, max));
    }

    public Videojuego aplicarDescuento(Long id, Double porcentaje) {
        Videojuego v = obtenerPorId(id);
        if (porcentaje < 0 || porcentaje > 100) {
            throw new IllegalArgumentException("El porcentaje debe estar entre 0 y 100");
        }
        double nuevoPrecio = v.getPrecio() * (1 - porcentaje / 100);
        v.setPrecio(nuevoPrecio);
        return calcularIva(videojuegoRepository.save(v));
    }

    // Validaciones
    private void validar(Videojuego v) {
        if (v.getTitulo() == null || v.getTitulo().isBlank()) {
            throw new IllegalArgumentException("El título no puede estar vacío");
        }
        if (v.getPrecio() == null || v.getPrecio() < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (v.getDesarrolladora() != null && v.getDesarrolladora().getId() != null) {
            Desarrolladora dev = desarrolladoraRepository
                    .findById(v.getDesarrolladora().getId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Desarrolladora no encontrada con id: " + v.getDesarrolladora().getId()));
            v.setDesarrolladora(dev);
        }
    }
}