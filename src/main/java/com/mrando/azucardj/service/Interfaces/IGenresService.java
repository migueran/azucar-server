package com.mrando.azucardj.service.Interfaces;

import java.util.List;
import com.mrando.azucardj.DTO.GenreDTO;
import com.mrando.azucardj.model.Genre;

public interface IGenresService {
    List<GenreDTO> fetch();
    Genre save(Genre genre);
    GenreDTO findById(Integer idGenre);
    GenreDTO findByName(String name);
    Genre update(Integer idGenre, Genre genre);
    void delete(Integer idGenre);
}