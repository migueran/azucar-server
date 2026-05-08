package com.mrando.azucardj.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.mrando.azucardj.model.Theme;

@Repository
public interface ThemesRepository extends JpaRepository<Theme, Integer> {
    @Query("SELECT t FROM Theme t WHERE t.name = ?1")
    List<Theme> findByName(String name);
    @Query("SELECT t FROM Theme t JOIN t.genres g WHERE g.id = ?1")
    List<Theme> findByGenre(Integer idGenre);
    @Query("SELECT t FROM Theme t JOIN t.artist a WHERE a.id = ?1")
    List<Theme> findByArtist(Integer idArtist);
}