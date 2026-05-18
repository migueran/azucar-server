package com.mrando.azucardj.service;

import java.util.List;
import java.util.Optional;

import com.mrando.azucardj.DTO.NetworkDTO;
import com.mrando.azucardj.model.Network;
import com.mrando.azucardj.repository.NetworksRepository;
import com.mrando.azucardj.service.Interfaces.INetworksService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NetworksService implements INetworksService {

   @Autowired
   private NetworksRepository repoNetworks;

   private NetworkDTO toDto(Network network) {
       return new NetworkDTO(network);
   }

   /** Retorna la entidad Network para uso interno (e.g. ContactsService.update). */
   public Network findNetworkById(Integer id) {
       return repoNetworks.findById(id).orElse(null);
   }

   @Override
   public List<NetworkDTO> fetch() {
      return ((List<Network>) repoNetworks.findAll()).stream().map(
        this::toDto
      ).toList();
   }

   @Override
   public Network save(Network network) {
        return repoNetworks.save(network);
   }

   @Override
   public NetworkDTO findById(Integer id) {
      Optional<Network> networkOptional = repoNetworks.findById(id);
      return networkOptional.map(this::toDto).orElse(null);
   }

   @Override
   public Network update(Integer idNetwork, Network network) {
     repoNetworks.findById(idNetwork).ifPresent(existingNetwork -> {
       existingNetwork.setName(network.getName());
       System.err.println("Updating network with ID: " + existingNetwork);
        repoNetworks.save(existingNetwork);
    });
    return repoNetworks.findById(idNetwork).orElse(null);
  }

   @Override
   public void delete(Integer id) {
     repoNetworks.deleteById(id);
   }

   @Override
   public NetworkDTO findByName(String name) {
    List<Network> networksList = (List<Network>) repoNetworks.findAll();
    for (Network network : networksList) {
        if (network.getName().toLowerCase().equals(
          name.replace("-", " ").toLowerCase()
        )) {
            return toDto(network);
        }
    }
    return null;
   }

}
