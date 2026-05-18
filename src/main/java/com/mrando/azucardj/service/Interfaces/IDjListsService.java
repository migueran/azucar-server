package com.mrando.azucardj.service.Interfaces;

import java.util.List;

import org.springframework.stereotype.Service;
import com.mrando.azucardj.DTO.DjListDTO;
import com.mrando.azucardj.model.DjList;

@Service
public interface IDjListsService {
  List<DjListDTO> fetch();
  DjList save(DjList djList);
  DjListDTO findById(Integer idDjList);
  DjListDTO findByName(String name);
  List<DjListDTO> findByOwner(Integer idOwner);
}
