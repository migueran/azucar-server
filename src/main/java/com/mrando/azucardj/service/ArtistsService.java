package com.mrando.azucardj.service;

import com.mrando.azucardj.repository.ArtistsRepository;
import com.mrando.azucardj.service.Interfaces.IArtistsService;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mrando.azucardj.DTO.ArtistDTO;
import com.mrando.azucardj.DTO.GenreDTO;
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
    public List<Artist> fetch() {
        return artistsRepository.findAll();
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
    public Optional<Artist> findById(Integer id) {
		    return artistsRepository.findById(id);
    }

    @Override
    public Optional<Artist> findByName(String name) {
		    return artistsRepository.findByName(name);
    }

    @Override
    public List<Artist> findByGenre(Integer idGenre) {
		    return artistsRepository.findByGenre(idGenre);
    }

}
