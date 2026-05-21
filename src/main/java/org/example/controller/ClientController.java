package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.ClientDto;
import org.example.model.Client;
import org.example.service.ClientService;
import org.example.utils.MappingUtils;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public ClientDto save(@RequestBody ClientDto clientDto) {
        Client saved = clientService.save(MappingUtils.toModel(clientDto));
        return MappingUtils.toDto(saved);
    }

    @GetMapping()
    @ResponseStatus(HttpStatus.OK)
    public List<ClientDto> getAll() {
        return clientService.getAll().stream()
                .map(MappingUtils::toDto)
                .toList();
    }
}
