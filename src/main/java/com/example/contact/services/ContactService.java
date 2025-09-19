package com.example.contact.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.contact.entities.Contact;
import com.example.contact.repositories.ContactRepository;
import com.example.contact.dtos.ContactRequest;
import com.example.contact.dtos.ContactResponse;
import com.example.contact.mappers.ContactMapper;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ContactService {

    @Autowired
    private ContactRepository repository;

    public List<ContactResponse> getAllContacts() {
        return repository.findAll()
                .stream()
                .map(ContactMapper::toDTO)
                .toList();
    }

    public ContactResponse getContactById(long id) {
        return repository.findById(id)
                .map(ContactMapper::toDTO)
                .orElseThrow(() -> new EntityNotFoundException("Contato não encontrado"));
    }

    public void deleteContactById(long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        } else {
            throw new EntityNotFoundException("Contato não existe");
        }
    }

    public ContactResponse saveContact(ContactRequest request) {
        Contact contact = ContactMapper.toEntity(request);
        Contact savedContact = repository.save(contact);
        return ContactMapper.toDTO(savedContact);
    }

    public void updateContact(ContactRequest request, long id) {
        Contact aux = repository.getReferenceById(id);
        aux.setFirstName(request.firstName());
        aux.setLastName(request.lastName());
        aux.setEmail(request.email());
        aux.setPhone(request.phone());
        aux.setAddress(request.address());
        aux.setCompany(request.company());

        repository.save(aux);
    }
}
