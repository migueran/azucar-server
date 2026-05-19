package com.mrando.azucardj.service;

import java.util.List;
import java.util.Optional;

import com.mrando.azucardj.DTO.GenreDTO;
import com.mrando.azucardj.DTO.GenreRequest;
import com.mrando.azucardj.model.Genre;
import com.mrando.azucardj.repository.GenresRepository;
import com.mrando.azucardj.service.Interfaces.IGenresService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GenresService implements IGenresService {

    @Autowired
	private GenresRepository repoGenres;

    private GenreDTO toDto(Genre genre) {
        return new GenreDTO(genre);
    }

    @Override
    public List<GenreDTO> fetch() {
        return ((List<Genre>) repoGenres.findAll()).stream().map(
            this::toDto
        ).toList();
    }

    @Override
    public GenreDTO save(GenreRequest genreRequest) {
        Genre genre = new Genre();
        genre.setName(genreRequest.name());
        Genre result = repoGenres.save(genre);
        return toDto(result);
    }

    @Override
    public GenreDTO findById(Integer idGenre) {
        Optional<Genre> genreOptional = repoGenres.findById(idGenre);
        return genreOptional.map(this::toDto).orElse(null);
    }

    @Override
    public GenreDTO update(Integer idGene, GenreRequest genreRequest) {
        Optional<Genre> genreOptional = repoGenres.findById(idGene);
        if (genreOptional.isPresent()) {
            Genre existingGenre = genreOptional.get();
            existingGenre.setName(genreRequest.name());
            Genre result = repoGenres.save(existingGenre);
            return toDto(result);
        }
        return null;
    }

    @Override
    public void delete(Integer idGenre) {
        repoGenres.deleteById(idGenre);
    }

    @Override
    public GenreDTO findByName(String name) {
        List<Genre> genresList = (List<Genre>) repoGenres.findAll();
        for (Genre genre : genresList) {
            if (genre.getName().toLowerCase().equals(name.replace("-", " ").toLowerCase())) {
                return toDto(genre);
            }
        }
        return null;
    }

    public List<Genre> formatGenres(List<Integer> ids) {
        return (List<Genre>) repoGenres.findAllById(ids);
    }
}
