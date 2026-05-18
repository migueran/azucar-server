package com.mrando.azucardj.service.Interfaces;

import java.util.List;
import com.mrando.azucardj.DTO.ItemDTO;
import com.mrando.azucardj.model.Item;
import org.springframework.stereotype.Service;

@Service
public interface IItemsService {
    List<ItemDTO> fetch();
    Item save(Item item);
    ItemDTO findById(Integer idItem);
    List<ItemDTO> findByOwner(Integer idOwner);
    List<Item> findByGenre(Integer idGenre);
    List<ItemDTO> findByTheme(Integer idThdeme);
}