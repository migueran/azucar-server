package com.mrando.azucardj.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mrando.azucardj.model.DjList;

@Repository
public interface DjListRepository extends JpaRepository<DjList, Integer> {
    DjList findByName(String name);
    List<DjList> findByOwner(Integer idOwner);
    List<DjList> findByItems(Integer idItem);
    List<DjList> findByItems_Theme_Id(Integer idTheme);
    List<DjList> findByItems_Theme_Genres_Id(Integer idGenre);
    List<DjList> findByItems_Theme_Artists_Id(Integer idArtist);
}
