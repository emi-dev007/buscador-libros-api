package com.example.buscador_libros.service;

import com.example.buscador_libros.DTO.RespuestaDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GuttendexService {
    @Autowired
    private RestTemplate restTemplate;

    private final String BASE_URL = "https://gutendex.com/books/";

    public RespuestaDTO buscarLibros(String titulo){
        String url = BASE_URL + "?search=" + titulo;
        RespuestaDTO respuesta = restTemplate.getForObject(url, RespuestaDTO.class);
        return respuesta;
    }
}
