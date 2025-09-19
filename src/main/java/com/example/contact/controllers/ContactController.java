package com.example.contact.controllers;

import java.net.URI;
import java.util.List;

import com.example.contact.services.ContactService;
import com.example.contact.dtos.ContactRequest;
import com.example.contact.dtos.ContactResponse;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("contacts")
public class ContactController {

    @Autowired
    private ContactService service;

    @GetMapping
    public ResponseEntity<List<ContactResponse>> getContacts() {
        return ResponseEntity.ok(service.getAllContacts());
    }

    @GetMapping("{id}")
    public ResponseEntity<ContactResponse> getContactById(@PathVariable long id) {
        return ResponseEntity.ok(service.getContactById(id));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteContactById(@PathVariable long id) {
        service.deleteContactById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<ContactResponse> saveContact(@Valid @RequestBody ContactRequest request) {
        ContactResponse newContact = service.saveContact(request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(newContact.id())
                .toUri();

        return ResponseEntity.created(location).body(newContact);
    }

    @PutMapping("{id}")
    public ResponseEntity<Void> updateContact(@PathVariable long id, @Valid @RequestBody ContactRequest request) {
        service.updateContact(request, id);
        return ResponseEntity.noContent().build();
    }
}
