package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.entity.ClientEntity;
import org.example.model.Client;
import org.example.repository.ClientRepository;
import org.example.utils.MappingUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;

    public Page<Client> getAll(Pageable pageable) {
        return clientRepository.findAll(pageable)
                .map(MappingUtils::toModel);
    }

    public Client save(Client client) {
        ClientEntity saved = clientRepository.save(MappingUtils.toEntity(client));
        client.setId(saved.getId());
        return client;
    }
}
