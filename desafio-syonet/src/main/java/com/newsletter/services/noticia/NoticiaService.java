package com.newsletter.services.noticia;

import com.newsletter.dtos.noticia.NoticiaDto;
import com.newsletter.entities.noticia.Noticia;
import com.newsletter.infra.email.repositories.noticia.NoticiaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NoticiaService {

    @Autowired
    private NoticiaRepository noticiaRepository;

    public void cadastrarNoticia(NoticiaDto noticiaDto) {
        Noticia noticia = new Noticia();
        noticia.setTitulo(noticiaDto.getTitulo());
        noticia.setDescricao(noticiaDto.getDescricao());
        noticia.setLink(noticiaDto.getLink());

        noticiaRepository.save(noticia);
    }
}
