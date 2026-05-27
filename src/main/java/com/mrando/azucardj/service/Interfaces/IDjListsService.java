package com.mrando.azucardj.service.Interfaces;

import java.util.List;
import org.springframework.stereotype.Service;
import com.mrando.azucardj.DTO.DjListDTO;
import com.mrando.azucardj.DTO.DjListRequest;

@Service
public interface IDjListsService {
  List<DjListDTO> fetch();
  DjListDTO save(DjListRequest djListRequest, String username);
  DjListDTO update(Integer id, DjListRequest djListRequest, String username);
  DjListDTO findById(Integer idDjList);
  DjListDTO findByName(String name);
  List<DjListDTO> findByOwner(Integer idOwner);
  void delete(Integer id, String username);
}
