package com.mrando.azucardj.service;

import com.mrando.azucardj.repository.ArtistsRepository;
import com.mrando.azucardj.service.Interfaces.IArtistsService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mrando.azucardj.DTO.ArtistDTO;
import com.mrando.azucardj.model.Artist;
import com.mrando.azucardj.model.Genre;

@Service
public class ArtistsService implements IArtistsService {

    private final GenresService genresService;
    @Autowired
    private ArtistsRepository artistsRepository;

    ArtistsService(GenresService genresService) {
      this.genresService = genresService;
    }

    @Override
    public List<ArtistDTO> fetch() {
        return artistsRepository.findAll().stream().map(
            ArtistDTO::new
        ).toList();
    }

    @Override
    public ArtistDTO save(ArtistDTO artistDTO) {
        Artist artist = new Artist();
        if(artistDTO.id() != null && artistDTO.id() != 0) {
            artist = artistsRepository.findById(artistDTO.id()).orElse(null);
        } else {
            artist.setName(artistDTO.name());
            artist.setGenres(artistDTO.genres().stream().map(
                genreDTO -> new Genre(genreDTO.id(), genreDTO.name())
            ).toList());
            artist = artistsRepository.save(artist);
        }
        return new ArtistDTO(artist);
    }

    @Override
    public ArtistDTO update(Integer id, ArtistDTO artistDTO) {
        Artist artist = artistsRepository.findById(id).orElse(null);
        if (artist != null) {
            artist.setName(artistDTO.name());
            List<Genre> genres = genresService.formatGenres(
                artistDTO.genres().stream().map( ge -> ge.id()).toList()
            );
            artist.setGenres(genres);
            artist = artistsRepository.save(artist);
        }
        return new ArtistDTO(artist);
    }

    @Override
    public ArtistDTO findById(Integer id) {
		    return artistsRepository.findById(id).map(
                ArtistDTO::new
            ).orElse(null);
    }

    @Override
    public ArtistDTO findByName(String name) {
		    return artistsRepository.findByName(name).map(ArtistDTO::new).orElse(null);
    }

    @Override
    public List<ArtistDTO> findByGenre(Integer idGenre) {
		    return artistsRepository.findByGenre(idGenre).stream().map(
                ArtistDTO::new
            ).toList();
    }

}
