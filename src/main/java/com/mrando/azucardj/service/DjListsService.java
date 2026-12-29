package com.mrando.azucardj.service;

import com.mrando.azucardj.DTO.DjListDTO;
import com.mrando.azucardj.DTO.DjListRequest;
import com.mrando.azucardj.repository.DjListRepository;
import com.mrando.azucardj.repository.UserRepository;
import java.util.List;
import com.mrando.azucardj.model.DjList;
import com.mrando.azucardj.model.User;
import com.mrando.azucardj.service.Interfaces.IDjListsService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DjListsService implements IDjListsService {

    private final UsersService usersService;

    @Autowired
    private DjListRepository djListRepository;

    DjListsService(UsersService usersService) {
      this.usersService = usersService;
    }

    private DjListDTO toDto(DjList djList) {
        return new DjListDTO(djList);
    }

    @Override
    @Transactional
    public List<DjListDTO> fetch() {
        return djListRepository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public DjListDTO save(DjListRequest djListRequest, String username) {
        User owner = usersService.findByUsername(username);
        if (owner == null)
            throw new RuntimeException("El usuario no tiene un perfil asociado");
        DjList djList = new DjList();
        djList.setName(djListRequest.name());
        djList.setOwner(List.of(owner));
        return toDto(djListRepository.save(djList));
    }

    @Override
    public DjListDTO update(Integer id, DjListRequest djListRequest, String username) {
        User owner = usersService.findByUsername(username);
        if (owner == null)
            throw new RuntimeException("El usuario no tiene un perfil asociado");
        DjList djList = djListRepository.findById(
            id
        ).orElseThrow(() -> new RuntimeException("DjList no encontrada"));
        if (!djList.getOwner().contains(owner))
            throw new RuntimeException(
                "El usuario no es el propietario de esta lista"
            );
        djList.setName(djListRequest.name());
        return toDto(djListRepository.save(djList));
    }

    @Override
    @Transactional
    public DjListDTO findById(Integer id) {
        return djListRepository.findById(id).map(this::toDto).orElse(null);
    }

    @Override
    @Transactional
    public DjListDTO findByName(String name) {
        DjList dl = djListRepository.findByName(name);
        return dl != null ? toDto(dl) : null;
    }

    @Override
    @Transactional
    public List<DjListDTO> findByOwner(Integer idOwner) {
        return djListRepository.findByOwner(idOwner).stream().map(this::toDto).toList();
    }

    @Override
    @Transactional
    public List<DjListDTO> findByItem(Integer idItem) {
        return djListRepository.findByItems(idItem).stream().map(this::toDto).toList();
    }

    @Override
    @Transactional
    public List<DjListDTO> findByTheme(Integer idTheme) {
        return djListRepository.findByItems_Theme_Id(idTheme).stream().distinct().map(this::toDto).toList();
    }

    @Override
    @Transactional
    public List<DjListDTO> findByGenre(Integer idGenre) {
        return djListRepository.findByItems_Theme_Genres_Id(idGenre).stream().distinct().map(this::toDto).toList();
    }

    @Override
    @Transactional
    public List<DjListDTO> findByArtist(Integer idArtist) {
        return djListRepository.findByItems_Theme_Artists_Id(idArtist).stream().distinct().map(this::toDto).toList();
    }

    @Override
    @Transactional
    public void delete(Integer id, String username) {
        User owner = usersService.findByUsername(username);
        if (owner == null)
            throw new RuntimeException("El usuario no tiene un perfil asociado");
        DjList djList = djListRepository.findById(
            id
        ).orElseThrow(() -> new RuntimeException("DjList no encontrada"));
        if (!djList.getOwner().contains(owner))
            throw new RuntimeException(
                "El usuario no es el propietario de esta lista"
            );
        djListRepository.delete(djList);
    }
}
