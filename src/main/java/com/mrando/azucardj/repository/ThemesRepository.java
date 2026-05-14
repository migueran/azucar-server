package com.mrando.azucardj.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mrando.azucardj.model.Theme;

@Repository
public interface ThemesRepository extends JpaRepository<Theme, Integer> {
    @Query("SELECT t FROM Theme t WHERE t.name LIKE CONCAT('%', :name, '%')")
    List<Theme> findByName(@Param("name") String name);
    @Query("SELECT t FROM Theme t JOIN t.genres g WHERE g.name = ?1")
    List<Theme> findByGenre(@Param("nameGenre") String nameGenre);
    @Query("SELECT t FROM Theme t JOIN t.artists a WHERE a.name LIKE CONCAT('%', :nameArtist, '%')")
    List<Theme> findByArtist(@Param("nameArtist") String nameArtist);
}
