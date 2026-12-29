package com.mrando.azucardj.service.Interfaces;

import java.util.List;
import com.mrando.azucardj.DTO.ItemDTO;
import com.mrando.azucardj.DTO.ItemRequest;
import org.springframework.stereotype.Service;

@Service
public interface IItemsService {
    List<ItemDTO> fetch();
    ItemDTO save(ItemRequest itemRequest, String username);
    ItemDTO update(Integer id, ItemRequest itemRequest, String username);
    ItemDTO findById(Integer idItem);
    List<ItemDTO> findByOwner(Integer idOwner);
    List<ItemDTO> findByGenre(Integer idGenre);
    List<ItemDTO> findByTheme(Integer idTheme);
    List<ItemDTO> findByDjList(Integer idDjList);
    List<ItemDTO> findByArtist(Integer idArtist);
    void delete(Integer id, String username);
}