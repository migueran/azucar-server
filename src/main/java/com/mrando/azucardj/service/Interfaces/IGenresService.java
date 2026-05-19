package com.mrando.azucardj.service.Interfaces;

import java.util.List;
import com.mrando.azucardj.DTO.GenreDTO;
import com.mrando.azucardj.DTO.GenreRequest;

public interface IGenresService {
    List<GenreDTO> fetch();
    GenreDTO save(GenreRequest genreRequest);
    GenreDTO findById(Integer idGenre);
    GenreDTO findByName(String name);
    GenreDTO update(Integer idGenre, GenreRequest genreRequest);
    void delete(Integer idGenre);
}