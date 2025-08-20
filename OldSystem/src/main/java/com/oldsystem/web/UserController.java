package com.oldsystem.web;

import com.oldsystem.entity.Client;
import com.oldsystem.repository.ClientRepository;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Component
public class UserController {
    private final ClientRepository clientRepository;

    public UserController(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @PostMapping("/clients")
    public List<Client> getAllClients(){
        return clientRepository.findAll();
    }

}
