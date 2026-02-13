package com.fede.libreria.repository;

import com.fede.libreria.entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibroRepository extends JpaRepository<Libro , Long>{


}
