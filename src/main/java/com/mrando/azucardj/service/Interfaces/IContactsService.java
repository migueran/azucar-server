package com.mrando.azucardj.service.Interfaces;

import java.util.List;
import com.mrando.azucardj.DTO.ContactDTO;
import com.mrando.azucardj.DTO.UserProfileDTO;
import com.mrando.azucardj.model.Contact;

public interface IContactsService {
    List<ContactDTO> fetch();
    List<ContactDTO> findByUserId(String userId);
    ContactDTO findById(Integer id);
    Contact save(Contact contact, String username);
    Contact update(Integer idContact, Contact contact, String username);
    void delete(Integer id, UserProfileDTO userProfile);
}
