package com.mrando.azucardj.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import com.mrando.azucardj.DTO.DjListDTO;
import com.mrando.azucardj.DTO.ItemDTO;
import com.mrando.azucardj.DTO.ItemRequest;
import com.mrando.azucardj.DTO.ThemeDTO;
import com.mrando.azucardj.repository.ItemsRepository;
import org.springframework.stereotype.Service;
import com.mrando.azucardj.model.DjList;
import com.mrando.azucardj.model.Item;
import com.mrando.azucardj.model.User;
import com.mrando.azucardj.service.Interfaces.IItemsService;

@Service
public class ItemsService implements IItemsService {

    private final ItemsRepository itemsRepository;
    private final ThemesService themesService;
    private final DjListsService djListsService;
    private final UsersService usersService;

    ItemsService(
        ItemsRepository itemsRepository,
        ThemesService themesService,
        DjListsService djListsService,
        UsersService usersService
    ) {
        this.itemsRepository = itemsRepository;
        this.themesService = themesService;
        this.djListsService = djListsService;
        this.usersService = usersService;
    }

    private ItemDTO toDto(Item item) {
        return new ItemDTO(item);
    }

    @Override
    public List<ItemDTO> fetch() {
        return itemsRepository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public ItemDTO save(ItemRequest itemRequest, String username) {
        User owner = usersService.findByUsername(username);
        if (owner == null)
            throw new RuntimeException("El usuario no tiene un perfil asociado");
        Item item = new Item();
        if (itemRequest.themeId() != null) {
            Optional<ThemeDTO> themeDTO = themesService.findById(
                itemRequest.themeId()
            );
            if(themeDTO.isPresent())
                item.setTheme(themeDTO.get().toEntity());
        }
        if (itemRequest.djListId() == null) {
            item.setDjLists(new ArrayList<>());
        }
        else {
            DjListDTO djListDTO = djListsService.findById(itemRequest.djListId());
            List<DjList> djLists = item.getDjLists().stream().filter(
                dj -> dj.getId() != null
            ).toList();
            djLists.add(djListDTO.toEntity());
            item.setDjLists(djLists);
        }
        item.setInitTime(itemRequest.initTime());
        item.setEndTime(itemRequest.endTime());
        return toDto(itemsRepository.save(item));
    }

    @Override
    public ItemDTO update(Integer id, ItemRequest itemRequest, String username) {
        Item item = itemsRepository.findById(id).orElse(null);
        if (item == null)
            throw new RuntimeException("Ítem no encontrado");
        if (itemRequest.themeId() != null) {
            Optional<ThemeDTO> themeDTO = themesService.findById(
                itemRequest.themeId()
            );
            if(themeDTO.isPresent())
                item.setTheme(themeDTO.get().toEntity());
        }
        if (itemRequest.djListId() != null) { //mrando //es un list
            DjListDTO djListDTO = djListsService.findById(
                itemRequest.djListId()
            );
            List<DjList> djLists = item.getDjLists();
            djLists.add(djListDTO.toEntity());
            item.setDjLists(djLists);
        }
        item.setInitTime(itemRequest.initTime());
        item.setEndTime(itemRequest.endTime());
        return toDto(itemsRepository.save(item));
    }

    @Override
    public ItemDTO findById(Integer idItem) {
        return itemsRepository.findById(idItem).map(this::toDto).orElse(null);
    }

    @Override
    public List<ItemDTO> findByOwner(Integer idOwner) {
        return itemsRepository.findByOwner_Id(
            idOwner
        ).stream().map(this::toDto).toList();
    }

    @Override
    public List<ItemDTO> findByGenre(Integer idGenre) {
        return itemsRepository.findByTheme_Genres_Id(
            idGenre
        ).stream().map(this::toDto).toList();
    }

    @Override
    public List<ItemDTO> findByTheme(Integer idTheme) {
        return itemsRepository.findByTheme_Id(
            idTheme
        ).stream().map(this::toDto).toList();
    }

    @Override
    public List<ItemDTO> findByDjList(Integer idDjList) {
        return itemsRepository.findByDjLists_Id(
            idDjList
        ).stream().map(this::toDto).toList();
    }

    @Override
    public List<ItemDTO> findByArtist(Integer idArtist) {
        return itemsRepository.findByTheme_Artists_Id(
            idArtist
        ).stream().map(this::toDto).toList();
    }

    @Override
    public void delete(Integer id, String username) {
        User owner = usersService.findByUsername(username);
        if (owner == null)
            throw new RuntimeException("El usuario no tiene un perfil asociado");
        Item item = itemsRepository.findById(id).orElse(null);
        if (item == null)
            throw new RuntimeException("Ítem no encontrado");
        itemsRepository.delete(item);
    }

}
