package com.fede.libreria.controller;

import com.fede.libreria.model.Libro;
import com.fede.libreria.repository.LibroRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/libros")
@CrossOrigin(origins = "*")
public class LibroController {

    private final LibroRepository libroRepository;

    public LibroController(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    @GetMapping
    public List<Libro> obtenerLibros() {
        return libroRepository.findAll();
    }
}
