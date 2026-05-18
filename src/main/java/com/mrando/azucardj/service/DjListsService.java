package com.mrando.azucardj.service;

import com.mrando.azucardj.DTO.DjListDTO;
import com.mrando.azucardj.repository.DjListRepository;
import java.util.List;
import com.mrando.azucardj.model.DjList;
import com.mrando.azucardj.service.Interfaces.IDjListsService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DjListsService implements IDjListsService {

    @Autowired
    private DjListRepository djListRepository;

    private DjListDTO toDto(DjList djList) {
        return new DjListDTO(djList);
    }

    @Override
    @Transactional
    public List<DjListDTO> fetch() {
        return djListRepository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public DjList save(DjList djList) {
        return djListRepository.save(djList);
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

}
