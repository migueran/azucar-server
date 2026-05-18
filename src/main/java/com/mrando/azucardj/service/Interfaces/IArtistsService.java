package com.mrando.azucardj.service.Interfaces;

import com.mrando.azucardj.DTO.ArtistDTO;
import java.util.List;

public interface IArtistsService {
    List<ArtistDTO> fetch();
    ArtistDTO save(ArtistDTO artist);
    ArtistDTO update(Integer id, ArtistDTO artist);
    ArtistDTO findById(Integer id);
    ArtistDTO findByName(String name);
    List<ArtistDTO> findByGenre(Integer idGenre);
}
