package com.mrando.azucardj.service;

import java.util.List;
import java.util.Optional;

import com.mrando.azucardj.DTO.NetworkDTO;
import com.mrando.azucardj.DTO.NetworkRequest;
import com.mrando.azucardj.model.Network;
import com.mrando.azucardj.repository.NetworksRepository;
import com.mrando.azucardj.service.Interfaces.INetworksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NetworksService implements INetworksService {

   @Autowired
   private NetworksRepository networksRepository;

   private NetworkDTO toDto(Network network) {
       return new NetworkDTO(network);
   }

   public Network findNetworkById(Integer id) {
       return networksRepository.findById(id).orElse(null);
   }

   @Override
   public List<NetworkDTO> fetch() {
      return ((List<Network>) networksRepository.findAll()).stream().map(
        this::toDto
      ).toList();
   }

   @Override
   public NetworkDTO save(NetworkRequest networkRequest) {
        Network network = new Network();
        network.setName(networkRequest.name());
        Network result = networksRepository.save(network);
        return new NetworkDTO(result);
   }

   @Override
   public NetworkDTO findById(Integer id) {
      Network network = networksRepository.findById(id).orElse(null);
      return network != null ? toDto(network) : null;
   }

   @Override
   public NetworkDTO update(Integer idNetwork, NetworkRequest networkRequest) {
     networksRepository.findById(idNetwork).ifPresent(existingNetwork -> {
       existingNetwork.setName(networkRequest.name());
        networksRepository.save(existingNetwork);
    });
    Network result = networksRepository.findById(idNetwork).orElse(null);
    return result != null ? new NetworkDTO(result) : null;
  }

   @Override
   public void delete(Integer id) {
     networksRepository.deleteById(id);
   }

   @Override
   public NetworkDTO findByName(String name) {
     Optional<Network> networkOptional = networksRepository.findByName(name);
     return networkOptional.map(this::toDto).orElse(null);
   }

}
