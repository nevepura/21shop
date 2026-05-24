package org.example.client.service;

import org.example.client.model.Client;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ClientService {
    Client save(Client client);
    Page<Client> getAll(Pageable pageable);
}

