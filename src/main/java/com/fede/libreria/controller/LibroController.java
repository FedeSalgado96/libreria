package com.fede.libreria.controller;

import com.fede.libreria.entity.Libro;
import com.fede.libreria.service.LibroService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/libros")
@CrossOrigin(origins = "*")
public class LibroController {

    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    // GET todos
    @GetMapping
    public List<Libro> obtenerLibros() {
        return libroService.obtenerLibros();
    }

    // GET por id
    @GetMapping("/{id}")
    public Libro obtenerLibro(@PathVariable Long id) {
        return libroService.obtenerLibroPorId(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));
    }

    // POST
    @PostMapping
    public Libro crearLibro(@RequestBody Libro libro) {
        return libroService.guardarLibro(libro);
    }

    // PUT
    @PutMapping("/{id}")
    public Libro actualizarLibro(@PathVariable Long id,
                                 @RequestBody Libro libro) {
        return libroService.actualizarLibro(id, libro);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void eliminarLibro(@PathVariable Long id) {
        libroService.eliminarLibro(id);
    }
}
