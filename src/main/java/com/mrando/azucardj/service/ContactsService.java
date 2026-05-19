package com.mrando.azucardj.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.mrando.azucardj.DTO.ContactDTO;
import com.mrando.azucardj.DTO.ContactRequest;
import com.mrando.azucardj.DTO.NetworkDTO;
import com.mrando.azucardj.DTO.UserProfileDTO;
import com.mrando.azucardj.model.Contact;
import com.mrando.azucardj.model.Profile;
import com.mrando.azucardj.repository.ContactsRepository;
import com.mrando.azucardj.service.Interfaces.IContactsService;

@Service
public class ContactsService implements IContactsService {

    @Autowired
    private ContactsRepository contactsRepository;

    @Autowired
    private NetworksService networkService;

    @Autowired
    private UsersService userService;

    private ContactDTO toDto(Contact c) {
        return new ContactDTO(c);
    }

    @Override
    public List<ContactDTO> fetch() {
        return ((List<Contact>) contactsRepository.findAll()).stream().map(
            this::toDto
        ).toList();
    }

    @Override
    public List<ContactDTO> findByUserId(String userId) {
        return contactsRepository.findByUserId(userId).stream().map(
            this::toDto
        ).toList();
    }

    @Override
    public ContactDTO findById(Integer id) {
        return contactsRepository.findById(id).map(
            this::toDto
        ).orElse(null);
    }

    @Override
    public ContactDTO save(ContactRequest contactRequest, String username) {
        Profile profile = userService.findByUsername(username).getProfile();
        if (profile == null) {
            throw new RuntimeException("El usuario no tiene un perfil asociado");
        }
        NetworkDTO network = networkService.findById(contactRequest.networkId());
        Contact contact = new Contact();
        contact.update(network.id(), network.name(), contactRequest.url());
        contact.setProfile(profile);
        return toDto(contactsRepository.save(contact));
    }

    @Override
    public ContactDTO update(Integer idContact, ContactRequest contactRequest, String username) {
        Contact existingContact = contactsRepository.findByUserIdAndUsername(
            idContact, username
        ).orElse(null);
        if (existingContact != null) {
            NetworkDTO newNetwork = networkService.findById(contactRequest.networkId());
            existingContact.update(newNetwork.id(), newNetwork.name(), contactRequest.url());
            Contact result = contactsRepository.save(existingContact);
            return toDto(result);
        } else {
            throw new RuntimeException("El contacto no pertenece al usuario actual o no existe");
        }
    }

    @Override
    public void delete(Integer id, UserProfileDTO userProfile) {
        Contact existingContact = contactsRepository.findById(id).orElse(null);
        Contact existingContactToUser = contactsRepository.findByUserIdAndUsername(
            userProfile.id(), userProfile.username() //mrando esto deberia ser una List
        ).orElse(null);
        if (
            existingContact != null &&
            existingContactToUser != null &&
            existingContactToUser.getId().equals(existingContact.getId())
        ) {
            contactsRepository.deleteById(id);
        } else {
            throw new RuntimeException("El contacto no pertenece al usuario actual o no existe");
        }
    }

}