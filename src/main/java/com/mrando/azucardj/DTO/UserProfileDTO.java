package com.mrando.azucardj.DTO;

import java.util.List;

public record UserProfileDTO(
  Integer id,
  String username,
  String name,
  String lastName,
  String email,
  List<ContactDTO> contacts
) {

  public UserProfileDTO(
    Integer id,
    String username,
    String name,
    String lastName,
    String email,
    List<ContactDTO> contacts
  ) {
    this.id = id;
    this.username = username;
    this.name = name;
    this.lastName = lastName;
    this.email = email;
    this.contacts = contacts;
  }

}
