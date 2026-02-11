package com.fede.libreria;

import com.fede.libreria.model.Libro;
import com.fede.libreria.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LibreriaApplication {

	public static void main(String[] args) {
		SpringApplication.run(LibreriaApplication.class, args);
	}

	@Bean
	CommandLineRunner initData(LibroRepository libroRepository) {
		return args -> {
			Libro libro = new Libro();
			libro.setTitulo("Clean Code");
			libro.setAutor("Robert C. Martin");
			libro.setEditorial("Prentice Hall");
			libro.setIsbn("123456789");
			libro.setStock(10);

			libroRepository.save(libro);

			System.out.println("Libro guardado correctamente");
		};
	}
}
