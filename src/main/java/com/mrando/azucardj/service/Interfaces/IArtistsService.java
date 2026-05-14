package com.mrando.azucardj.service.Interfaces;

import com.mrando.azucardj.DTO.ArtistDTO;
import com.mrando.azucardj.model.Artist;
import java.util.List;
import java.util.Optional;

public interface IArtistsService {
    List<Artist> fetch();
    ArtistDTO save(ArtistDTO artist);
    ArtistDTO update(Integer id, ArtistDTO artist); 
    Optional<Artist> findById(Integer id);
    Optional<Artist> findByName(String name);
    List<Artist> findByGenre(Integer idGenre);
}
