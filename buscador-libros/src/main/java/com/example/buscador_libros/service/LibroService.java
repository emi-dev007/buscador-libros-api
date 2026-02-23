package com.example.buscador_libros.service;

import com.example.buscador_libros.DTO.AutorDTO;
import com.example.buscador_libros.DTO.LibroDTO;
import com.example.buscador_libros.model.Autor;
import com.example.buscador_libros.model.Libro;
import com.example.buscador_libros.repository.AutorRepository;
import com.example.buscador_libros.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroService {
    @Autowired
    LibroRepository libroRepository;

    @Autowired
    AutorRepository autorRepository;

    public Libro guardarLibro(LibroDTO libroDTO){
        AutorDTO autorDTO = libroDTO.getAuthors().get(0);

        Autor autor = new Autor(
                autorDTO.getName(),
                autorDTO.getBirth_year(),
                autorDTO.getDeath_year()
        );
        autor = autorRepository.save(autor);

        Libro libro = new Libro();
        libro.setTitulo(libroDTO.getTitle());
        libro.setIdioma(libroDTO.getLanguages().get(0));
        libro.setDescargas(libroDTO.getDownload_count());
        libro.setAutor(autor);

        return libroRepository.save(libro);

    }

    public List<Libro> listarLibros(){
        return libroRepository.findAll();
    }
}
