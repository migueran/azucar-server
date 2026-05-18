package com.mrando.azucardj.service.Interfaces;

import java.util.List;
import com.mrando.azucardj.DTO.NetworkDTO;
import com.mrando.azucardj.model.Network;

public interface INetworksService {
  List<NetworkDTO> fetch();
  Network save(Network network);
  NetworkDTO findById(Integer idNetwork);
  NetworkDTO findByName(String name);
  Network update(Integer idNetwork, Network network);
  void delete(Integer id);
}
