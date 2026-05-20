package com.mrando.azucardj.service;

import com.mrando.azucardj.DTO.ItemDTO;
import com.mrando.azucardj.DTO.ItemRequest;
import com.mrando.azucardj.repository.DjListRepository;
import com.mrando.azucardj.repository.ItemsRepository;
import com.mrando.azucardj.repository.ThemesRepository;
import java.util.List;
import com.mrando.azucardj.model.DjList;
import com.mrando.azucardj.model.Item;
import com.mrando.azucardj.model.Theme;
import com.mrando.azucardj.service.Interfaces.IItemsService;

import org.springframework.stereotype.Service;

@Service
public class ItemsService implements IItemsService {

    private final ItemsRepository itemsRepository;
    private final ThemesRepository themesRepository;
    private final DjListRepository djListRepository;

    ItemsService(ItemsRepository itemsRepository, ThemesRepository themesRepository, DjListRepository djListRepository) {
        this.itemsRepository = itemsRepository;
        this.themesRepository = themesRepository;
        this.djListRepository = djListRepository;
    }

    private ItemDTO toDto(Item item) {
        return new ItemDTO(item);
    }

    @Override
    public List<ItemDTO> fetch() {
        return itemsRepository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public ItemDTO save(ItemRequest itemRequest) {
        Theme theme = themesRepository.getReferenceById(itemRequest.themeId());
        DjList djList = djListRepository.getReferenceById(itemRequest.djListId());
        Item item = new Item();
        item.setIdTheme(theme);
        item.setDjLists(djList);
        item.setInitTime(itemRequest.initTime());
        item.setEndTime(itemRequest.endTime());
        Item result = itemsRepository.save(item);
        return toDto(result);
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
    public List<ItemDTO> findByGenre(Integer idGenre) { //mrando
        return itemsRepository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public List<ItemDTO> findByTheme(Integer idTheme) {
        return itemsRepository.findAll().stream().map(this::toDto).toList();
    }
}
