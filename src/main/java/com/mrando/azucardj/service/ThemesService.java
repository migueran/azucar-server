package com.mrando.azucardj.service;

import com.mrando.azucardj.repository.ThemesRepository;
import java.util.List;
import java.util.Optional;

import com.mrando.azucardj.DTO.ArtistDTO;
import com.mrando.azucardj.DTO.ThemeDTO;
import com.mrando.azucardj.DTO.VideoDTO;
import com.mrando.azucardj.model.Artist;
import com.mrando.azucardj.model.Genre;
import com.mrando.azucardj.model.Theme;
import com.mrando.azucardj.model.Video;
import com.mrando.azucardj.service.Interfaces.IThemesService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ThemesService implements IThemesService {

    @Autowired
    private ThemesRepository themesRepository;

    @Autowired
    private ArtistsService artistsService;

    @Autowired
    private VideosService videoService;

    ThemesService(
        ThemesRepository themesRepository,
        VideosService videoService,
        ArtistsService artistsService
    ) {
        this.themesRepository = themesRepository;
        this.videoService = videoService;
        this.artistsService = artistsService;
    }

    @Override
    public List<ThemeDTO> fetch() {
        return themesRepository.findAll().stream().map(
            ThemeDTO::new
        ).toList();
    }

    @Override
    public ThemeDTO save(ThemeDTO theme) {
        VideoDTO videoDTO = videoService.save(theme.video());
        Video video = new Video(videoDTO.id(), videoDTO.name(), videoDTO.url());
        List<ArtistDTO> artistsDTO = theme.getArtists().stream().map(
            ar -> artistsService.save(ar)
        ).toList();
        List<Artist> artists = artistsDTO.stream().map(
            a -> new Artist(a.id(), a.name())
        ).toList();
        List<Genre> genres = theme.genres().stream().map(
            genreDTO -> new Genre(genreDTO.id(), genreDTO.name())
        ).toList();
        Theme newTheme = new Theme();
        newTheme.updateTheme(theme.name(), video, artists, genres);
        return new ThemeDTO(themesRepository.save(newTheme));
    }

    @Override
    public ThemeDTO update(Integer idTheme, ThemeDTO theme) {
        Optional<Theme> themeOptional = themesRepository.findById(idTheme);
        VideoDTO videoDTO = videoService.save(theme.video());
        Video video = new Video(videoDTO.id(), videoDTO.name(), videoDTO.url());
        List<ArtistDTO> artistsDTO = theme.getArtists().stream().map(
            ar -> artistsService.save(ar)
        ).toList();
        List<Artist> artists = artistsDTO.stream().map(
            a -> new Artist(a.id(), a.name())
        ).toList();
        List<Genre> genres = theme.genres().stream().map(
            genreDTO -> new Genre(genreDTO.id(), genreDTO.name())
        ).toList();
        if (themeOptional.isPresent()) {
            Theme existingTheme = themeOptional.get();
            existingTheme.updateTheme(theme.name(), video, artists, genres);;
            return new ThemeDTO(themesRepository.save(existingTheme));
        }
        return null;
    }

    @Override
    public Optional<ThemeDTO> findById(Integer idTheme) {
        return themesRepository.findById(idTheme).map(ThemeDTO::new);
    }

    @Override
    public List<ThemeDTO> findByGenre(String nameGenre) {
        return themesRepository.findByGenre(nameGenre).stream().map(
            ThemeDTO::new
        ).toList();
    }

    @Override
    public List<ThemeDTO> findByArtist(String nameArtist) {
        return themesRepository.findByArtist(nameArtist).stream().map(
            ThemeDTO::new
        ).toList();
    }

    @Override
    public List<ThemeDTO> findByName(String name) {
        return themesRepository.findByName(name).reversed().stream().map(
            ThemeDTO::new
        ).toList();
    }

}