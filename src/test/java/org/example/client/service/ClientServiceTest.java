package org.example.client.service;

import org.example.client.entity.ClientEntity;
import org.example.client.model.Client;
import org.example.client.repository.ClientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClientServiceTest {

    @Mock
    private ClientRepository clientRepository;

    @InjectMocks
    private ClientServiceImpl clientService;

    private Client client;
    private ClientEntity clientEntity;

    @BeforeEach
    void setUp() {
        client = new Client();
        client.setName("Mario");
        client.setSurname("Rossi");
        client.setBirthDate(LocalDateTime.of(1990, 1, 15, 0, 0));
        client.setFiscalCode("RSSMRA90A15H501Z");
        client.setEmail("mario.rossi@example.com");

        clientEntity = new ClientEntity();
        clientEntity.setId(1);
        clientEntity.setName("Mario");
        clientEntity.setSurname("Rossi");
        clientEntity.setBirthDate(LocalDateTime.of(1990, 1, 15, 0, 0));
        clientEntity.setFiscalCode("RSSMRA90A15H501Z");
        clientEntity.setEmail("mario.rossi@example.com");
    }

    @Test
    void save_shouldReturnClientWithGeneratedId() {
        when(clientRepository.save(any(ClientEntity.class))).thenReturn(clientEntity);

        Client result = clientService.save(client);

        assertNotNull(result);
        assertEquals(1, result.getId());
        assertEquals("Mario", result.getName());
        assertEquals("Rossi", result.getSurname());
        assertEquals("RSSMRA90A15H501Z", result.getFiscalCode());
        assertEquals("mario.rossi@example.com", result.getEmail());
        verify(clientRepository, times(1)).save(any(ClientEntity.class));
    }

    @Test
    void save_shouldMapAllFieldsToEntity() {
        when(clientRepository.save(any(ClientEntity.class))).thenReturn(clientEntity);

        clientService.save(client);

        verify(clientRepository).save(argThat(entity ->
                "Mario".equals(entity.getName()) &&
                "Rossi".equals(entity.getSurname()) &&
                "RSSMRA90A15H501Z".equals(entity.getFiscalCode()) &&
                "mario.rossi@example.com".equals(entity.getEmail())
        ));
    }

    @Test
    void getAll_shouldReturnMappedClientList() {
        Pageable pageable = PageRequest.of(0, 10);
        when(clientRepository.findAll(pageable)).thenReturn(new PageImpl<>(List.of(clientEntity)));

        Page<Client> result = clientService.getAll(pageable);

        assertEquals(1, result.getTotalElements());
        Client returned = result.getContent().get(0);
        assertEquals(1, returned.getId());
        assertEquals("Mario", returned.getName());
        assertEquals("Rossi", returned.getSurname());
        assertEquals("RSSMRA90A15H501Z", returned.getFiscalCode());
        assertEquals("mario.rossi@example.com", returned.getEmail());
        verify(clientRepository, times(1)).findAll(pageable);
    }

    @Test
    void getAll_shouldReturnEmptyListWhenNoClients() {
        Pageable pageable = PageRequest.of(0, 10);
        when(clientRepository.findAll(pageable)).thenReturn(new PageImpl<>(List.of()));

        Page<Client> result = clientService.getAll(pageable);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }
}

