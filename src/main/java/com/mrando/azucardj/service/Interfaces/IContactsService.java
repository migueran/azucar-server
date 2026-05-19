package com.mrando.azucardj.service.Interfaces;

import java.util.List;
import com.mrando.azucardj.DTO.ContactDTO;
import com.mrando.azucardj.DTO.ContactRequest;
import com.mrando.azucardj.DTO.UserProfileDTO;

public interface IContactsService {
    List<ContactDTO> fetch();
    List<ContactDTO> findByUserId(String userId);
    ContactDTO findById(Integer id);
    ContactDTO save(ContactRequest contactRequest, String username);
    ContactDTO update(Integer idContact, ContactRequest contactRequest, String username);
    void delete(Integer id, UserProfileDTO userProfile);
}
