package com.mrando.azucardj.service.Interfaces;

import java.util.List;
import java.util.Optional;

import com.mrando.azucardj.DTO.ThemeDTO;

public interface IThemesService {
    List<ThemeDTO> fetch();
    ThemeDTO save(ThemeDTO theme);
    ThemeDTO update(Integer idTheme, ThemeDTO theme);
    Optional<ThemeDTO> findById(Integer idTheme);
    List<ThemeDTO> findByGenre(String nameGenre);
    List<ThemeDTO> findByArtist(String nameArtist);
    List<ThemeDTO> findByName(String name);
}