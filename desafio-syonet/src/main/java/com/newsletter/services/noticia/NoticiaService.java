package com.newsletter.services.noticia;

import java.util.List;

import com.newsletter.config.EmailService;
import com.newsletter.dtos.noticia.NoticiaDto;
import com.newsletter.entities.cliente.Cliente;
import com.newsletter.entities.noticia.Noticia;
import com.newsletter.infra.repositories.cliente.ClienteRepository;
import com.newsletter.infra.repositories.noticia.NoticiaRepository;
import com.newsletter.utils.EmailBody;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class NoticiaService {

    @Autowired
    private NoticiaRepository noticiaRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private EmailService emailService;

    public void cadastrarNoticia(NoticiaDto noticiaDto) {
        Noticia noticia = Noticia.builder()
                .titulo(noticiaDto.getTitulo())
                .descricao(noticiaDto.getDescricao())
                .link(noticiaDto.getLink())
                .build();
        noticiaRepository.save(noticia);
    }

    public void enviarNoticiaPorId(Long id, Cliente cliente) {
        Noticia noticia = noticiaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notícia não encontrada"));

        String corpoEmail = EmailBody.gerarCorpoEmail(cliente, List.of(noticia));
        emailService.sendEmail(cliente.getEmail(), "Notícias do dia", corpoEmail);
    }

    @Scheduled(cron = "0 0 8 * * *", zone = "America/Sao_Paulo") 
    public void enviarNoticiasDiarias() {
        List<Cliente> clientes = clienteRepository.findAll();
        List<Noticia> noticias = noticiaRepository.findAll();

        if (noticias.isEmpty()) {
            return; 
        }

        for (Cliente cliente : clientes) {
            String corpoEmail = EmailBody.gerarCorpoEmail(cliente, noticias);
            emailService.sendEmail(cliente.getEmail(), "Notícias do dia", corpoEmail);
        }
    }
    public Noticia buscarPorId(Long id) {
        return noticiaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
    }

    public List<Noticia> listarTodos() {
        return noticiaRepository.findAll();
    }
}

