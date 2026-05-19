package com.mrando.azucardj.service.Interfaces;

import java.util.List;
import com.mrando.azucardj.DTO.NetworkDTO;
import com.mrando.azucardj.DTO.NetworkRequest;

public interface INetworksService {
  List<NetworkDTO> fetch();
  NetworkDTO save(NetworkRequest networkRequest);
  NetworkDTO findById(Integer idNetwork);
  NetworkDTO findByName(String name);
  NetworkDTO update(Integer idNetwork, NetworkRequest networkRequest);
  void delete(Integer id);
}
