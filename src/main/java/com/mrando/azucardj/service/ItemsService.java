package com.mrando.azucardj.service;

import com.mrando.azucardj.DTO.ItemDTO;
import com.mrando.azucardj.DTO.ItemRequest;
import com.mrando.azucardj.repository.DjListRepository;
import com.mrando.azucardj.repository.ItemsRepository;
import com.mrando.azucardj.repository.ThemesRepository;

import java.util.ArrayList;
import java.util.List;
import com.mrando.azucardj.model.DjList;
import com.mrando.azucardj.model.Item;
import com.mrando.azucardj.model.Theme;
// import com.mrando.azucardj.model.User; //mrando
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
        System.err.println("Theme ID: " + itemRequest.themeId());
        System.err.println("DjList ID: " + itemRequest.djListId());
        Item item = new Item();
        if (itemRequest.themeId() != null) {
            Theme theme = themesRepository.findById(itemRequest.themeId()).orElse(null);
            item.setIdTheme(theme);
        }
        if (itemRequest.djListId() == null) {
            item.setDjLists(new ArrayList<>());
        }
        else {
            DjList djList = djListRepository.findById(itemRequest.djListId()).orElse(null);
            // 2. Si la lista NO es null, pero el cliente mandó objetos vacíos por error
            // (por ejemplo: un JSON con "objetosB": [ {} ] que genera elementos con ID null)
            // filtramos para quedarnos SOLO con los que sí tienen un ID válido.
            List<DjList> djLists = item.getDjLists();
            djLists.add(djList);
            item.setDjLists(djLists);
        }
        // User owner = userRepository.getReferenceById(djListRequest.ownerId());
        // item.setidOwner(List.of(owner)); // mrando // viene del controller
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
