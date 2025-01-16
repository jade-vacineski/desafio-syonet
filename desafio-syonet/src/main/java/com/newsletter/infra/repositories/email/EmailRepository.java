package com.newsletter.infra.repositories.email;

import java.util.UUID;

import com.newsletter.entities.email.Email;

import org.springframework.data.jpa.repository.JpaRepository;


public interface EmailRepository extends JpaRepository<Email, UUID> {
}
