package com.newsletter.services.cliente;

import java.util.List;

import com.newsletter.dtos.cliente.ClienteDto;
import com.newsletter.entities.cliente.Cliente;
import com.newsletter.infra.repositories.cliente.ClienteRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClienteService {
     @Autowired
    private ClienteRepository clienteRepository;

    public Cliente salvar(ClienteDto clienteDto) {
        Cliente cliente = Cliente.builder()
                .nome(clienteDto.getNome())
                .email(clienteDto.getEmail())
                .dataNascimento(clienteDto.getDataNascimento())
                .build();
                
        return clienteRepository.save(cliente);
    }

    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
    }
    
}
