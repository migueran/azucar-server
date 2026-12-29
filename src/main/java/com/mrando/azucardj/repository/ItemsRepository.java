package com.mrando.azucardj.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mrando.azucardj.model.Item;

@Repository
public interface ItemsRepository extends JpaRepository<Item, Integer> {
    List<Item> findByOwner_Id(Integer idOwner);
    List<Item> findByTheme_Id(Integer idTheme);
    List<Item> findByTheme_Genres_Id(Integer idGenre);
    List<Item> findByDjLists_Id(Integer idDjList);
    List<Item> findByTheme_Artists_Id(Integer idArtist);
}