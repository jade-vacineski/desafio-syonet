package com.newsletter.controllers.noticia;

import java.util.List;

import com.newsletter.dtos.noticia.NoticiaDto;
import com.newsletter.entities.cliente.Cliente;
import com.newsletter.entities.noticia.Noticia;
import com.newsletter.services.cliente.ClienteService;
import com.newsletter.services.noticia.NoticiaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/noticias")
public class NoticiaController {

    @Autowired
    private NoticiaService noticiaService;

    @Autowired
    private ClienteService clienteService;

    @PostMapping
    public ResponseEntity<String> cadastrarNoticia(
        @Valid @RequestBody NoticiaDto noticiaDto) {
        noticiaService.cadastrarNoticia(noticiaDto);
        return new ResponseEntity<>("Notícia criada com sucesso", HttpStatus.CREATED);
    }

    @GetMapping("/{noticiaId}/enviar-email/{clienteId}")
    public String enviarEmailNoticia(@PathVariable Long noticiaId, @PathVariable Long clienteId) {
        Cliente cliente = clienteService.buscarPorId(clienteId);
        Noticia noticia = noticiaService.buscarPorId(noticiaId);
        noticiaService.enviarNoticiaPorId(noticiaId, cliente);
        return "Email enviado para o cliente com ID " + clienteId + " sobre a notícia com ID " + noticiaId;
    }

    @GetMapping
    public ResponseEntity<List<Noticia>> listarNoticias() {
        List<Noticia> noticias = noticiaService.listarTodos();
        return new ResponseEntity<>(noticias, HttpStatus.OK);
    }

}
