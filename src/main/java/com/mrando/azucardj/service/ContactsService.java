package com.mrando.azucardj.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.mrando.azucardj.DTO.ContactDTO;
import com.mrando.azucardj.DTO.NetworkDTO;
import com.mrando.azucardj.DTO.UserProfileDTO;
import com.mrando.azucardj.model.Contact;
import com.mrando.azucardj.model.Profile;
import com.mrando.azucardj.repository.ContactsRepository;
import com.mrando.azucardj.service.Interfaces.IContactsService;

@Service
public class ContactsService implements IContactsService {

    @Autowired
    private ContactsRepository repoContacts;

    @Autowired
    private NetworksService networkService;

    @Autowired
    private UsersService userService;

    private ContactDTO toDto(Contact c) {
        return new ContactDTO(c);
    }

    @Override
    public List<ContactDTO> fetch() {
        return ((List<Contact>) repoContacts.findAll()).stream().map(
            this::toDto
        ).toList();
    }

    @Override
    public List<ContactDTO> findByUserId(String userId) {
        return repoContacts.findByUserId(userId).stream().map(
            this::toDto
        ).toList();
    }

    @Override
    public ContactDTO findById(Integer id) {
        return repoContacts.findById(id).map(
            this::toDto
        ).orElse(null);
    }

    // /** Non-interface helper for operations that need the Contact entity (e.g. delete ownership check). */
    // public Contact findById(Integer id) {
    //     return repoContacts.findById(id).orElse(null);
    // } //mrando

    @Override
    public Contact save(Contact contact, String username) {
        if (contact.getProfile() == null) {
            Profile profile = userService.findByUsername(username).getProfile();
            if (profile == null) {
                throw new RuntimeException("El usuario no tiene un perfil asociado");
            }
            contact.setProfile(profile);
        }

        return repoContacts.save(contact);
    }

    @Override
    public Contact update(Integer idContact, Contact contact, String username) {
        Contact existingContact = repoContacts.findByUserIdAndUsername(
            idContact, username
        ).orElse(null);
        if (existingContact != null) {
            NetworkDTO newNetwork = networkService.findById(contact.getNetwork().getId());
            existingContact.update( newNetwork.id(), newNetwork.name(), contact.getUrl()); //mrando
            return repoContacts.save(existingContact);
        } else {
            throw new RuntimeException("El contacto no pertenece al usuario actual o no existe");
        }
    }

    @Override
    public void delete(Integer id, UserProfileDTO userProfile) {
        Contact existingContact = repoContacts.findById(id).orElse(null);
        Contact existingContactToUser = repoContacts.findByUserIdAndUsername(
            userProfile.id(), userProfile.username() //mrando esto deberia ser una List
        ).orElse(null);
        if (
            existingContact != null &&
            existingContactToUser != null &&
            existingContactToUser.getId().equals(existingContact.getId())
        ) {
            repoContacts.deleteById(id);
        } else {
            throw new RuntimeException("El contacto no pertenece al usuario actual o no existe");
        }
    }

}