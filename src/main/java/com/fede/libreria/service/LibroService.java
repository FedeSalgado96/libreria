package com.fede.libreria.service;

import com.fede.libreria.entity.Libro;
import com.fede.libreria.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {

    private final LibroRepository libroRepository;

    public LibroService(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    // CREATE
    public Libro guardarLibro(Libro libro) {
        return libroRepository.save(libro);
    }

    // READ - todos
    public List<Libro> obtenerLibros() {
        return libroRepository.findAll();
    }

    // READ - por id
    public Optional<Libro> obtenerLibroPorId(Long id) {
        return libroRepository.findById(id);
    }

    // UPDATE
    public Libro actualizarLibro(Long id, Libro libroActualizado) {
        return libroRepository.findById(id)
                .map(libro -> {
                    libro.setTitulo(libroActualizado.getTitulo());
                    libro.setAutor(libroActualizado.getAutor());
                    return libroRepository.save(libro);
                })
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));
    }

    // DELETE
    public void eliminarLibro(Long id) {
        libroRepository.deleteById(id);
    }
}
