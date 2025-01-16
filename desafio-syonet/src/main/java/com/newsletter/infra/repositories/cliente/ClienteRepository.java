package com.newsletter.infra.repositories.cliente;

import com.newsletter.entities.cliente.Cliente;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long>  {
    
}
