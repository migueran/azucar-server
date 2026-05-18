package com.mrando.azucardj.DTO;

import com.mrando.azucardj.model.Network;

public record NetworkDTO(
  Integer id,
  String name
) {
  public NetworkDTO(Network network) {
    this(network.getId(), network.getName());
  }
}
