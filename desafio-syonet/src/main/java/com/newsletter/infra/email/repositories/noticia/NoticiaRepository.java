package com.newsletter.infra.email.repositories.noticia;

import com.newsletter.entities.noticia.Noticia;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NoticiaRepository extends JpaRepository<Noticia, Long>  {
    
}

