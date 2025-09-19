package com.example.contact.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.contact.entities.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}
