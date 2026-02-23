package com.example.buscador_libros.DTO;

import java.util.List;

public class RespuestaDTO {
    private Integer count;
    private List<LibroDTO> results;

    public RespuestaDTO(){}

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public List<LibroDTO> getResults() {
        return results;
    }

    public void setResults(List<LibroDTO> results) {
        this.results = results;
    }
}
