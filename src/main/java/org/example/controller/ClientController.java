package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.controller.request.ClientAddRequest;
import org.example.controller.response.ClientAddResponse;
import org.example.controller.response.ClientGetAllResponse;
import org.example.model.Client;
import org.example.service.ClientService;
import org.example.utils.MappingUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @PostMapping()
    public ResponseEntity<ClientAddResponse> add(@RequestBody ClientAddRequest request) {
        Client saved = clientService.save(MappingUtils.toModel(request.getClientDto()));
        ClientAddResponse response = new ClientAddResponse();
        response.setClientDto(MappingUtils.toDto(saved));
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping()
    public ResponseEntity<ClientGetAllResponse> getAll(
            Pageable pageable) {
        Page<Client> pageResult = clientService.getAll(pageable);

        ClientGetAllResponse response = new ClientGetAllResponse();
        response.setClients(pageResult.stream().map(MappingUtils::toDto).toList());
        response.setCurrentPage(pageResult.getNumber());
        response.setTotalItems(pageResult.getTotalElements());
        response.setTotalPages(pageResult.getTotalPages());

        return ResponseEntity.ok(response);
    }
}
