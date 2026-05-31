package org.example.client.service;

import lombok.RequiredArgsConstructor;
import org.example.client.entity.ClientEntity;
import org.example.client.model.Client;
import org.example.client.repository.ClientRepository;
import org.example.utils.MappingUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;

    @Override
    public Page<Client> getAll(Pageable pageable) {
        return clientRepository.findAll(pageable)
                .map(MappingUtils::toModel);
    }

    @Override
    public Client add(Client client) {
        client.setId(null);
        ClientEntity saved = clientRepository.save(MappingUtils.toEntity(client));
        return MappingUtils.toModel(saved);
    }
}
