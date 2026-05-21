package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.entity.ClientEntity;
import org.example.model.Client;
import org.example.repository.ClientRepository;
import org.example.utils.MappingUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;

    public List<Client> getAll() {
        return clientRepository.findAll().stream()
                .map(MappingUtils::toModel)
                .toList();
    }

    public Client save(Client client) {
        ClientEntity saved = clientRepository.save(MappingUtils.toEntity(client));
        client.setId(saved.getId());
        return client;
    }
}
