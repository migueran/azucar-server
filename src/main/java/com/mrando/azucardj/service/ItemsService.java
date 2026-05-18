package com.mrando.azucardj.service;

import com.mrando.azucardj.DTO.ItemDTO;
import com.mrando.azucardj.repository.ItemsRepository;
import java.util.List;
import com.mrando.azucardj.model.Item;
import com.mrando.azucardj.service.Interfaces.IItemsService;

import org.springframework.stereotype.Service;

@Service
public class ItemsService implements IItemsService {

    private final ItemsRepository itemsRepository;
    ItemsService(ItemsRepository itemsRepository) {
      this.itemsRepository = itemsRepository;
    }

    private ItemDTO toDto(Item item) {
        return new ItemDTO(item);
    }

    @Override
    public List<ItemDTO> fetch() {
        return itemsRepository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public Item save(Item item) {
        return itemsRepository.save(item);
    }

    @Override
    public ItemDTO findById(Integer idItem) {
        return itemsRepository.findById(idItem).map(this::toDto).orElse(null);
    }

    @Override
    public List<ItemDTO> findByOwner(Integer idOwner) {
        return itemsRepository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public List<Item> findByGenre(Integer idGenre) { //mrando
        return itemsRepository.findAll();
    }

    @Override
    public List<ItemDTO> findByTheme(Integer idTheme) {
        return itemsRepository.findAll().stream().map(this::toDto).toList();
    }
}
