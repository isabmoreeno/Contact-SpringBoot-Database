package com.example.contact.mappers;

import com.example.contact.entities.Contact;
import com.example.contact.dtos.ContactRequest;
import com.example.contact.dtos.ContactResponse;

public class ContactMapper {

    public static Contact toEntity(ContactRequest request) {
        Contact c = new Contact();
        c.setFirstName(request.firstName());
        c.setLastName(request.lastName());
        c.setEmail(request.email());
        c.setPhone(request.phone());
        c.setAddress(request.address());
        c.setCompany(request.company());
        return c;
    }

    public static ContactResponse toDTO(Contact contact) {
        return new ContactResponse(
            contact.getId(),
            contact.getFirstName(),
            contact.getLastName(),
            contact.getEmail(),
            contact.getPhone(),
            contact.getAddress(),
            contact.getCompany()
        );
    }
}
