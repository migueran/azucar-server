package com.mrando.azucardj.DTO;

import com.mrando.azucardj.model.Contact;

public record ContactDTO(
  Integer id,
  NetworkDTO network,
  String url
) {
  public ContactDTO(Contact contact) {
    this(
      contact.getId(),
      contact.getNetwork() != null
          ? new NetworkDTO(contact.getNetwork())
          : null,
      contact.getUrl()
    );
  }
}

