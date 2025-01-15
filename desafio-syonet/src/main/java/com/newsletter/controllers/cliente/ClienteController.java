package com.newsletter.controllers.cliente;

import com.newsletter.dtos.cliente.ClienteDto;
import com.newsletter.entities.cliente.Cliente;
import com.newsletter.services.cliente.ClienteService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @PostMapping
    public ResponseEntity<Cliente> criarCliente(@Valid @RequestBody ClienteDto clienteDto) {
        Cliente cliente = clienteService.salvar(clienteDto);
        return new ResponseEntity<>(cliente, HttpStatus.CREATED);
    }
}

