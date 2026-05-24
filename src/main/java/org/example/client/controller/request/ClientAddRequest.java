package org.example.client.controller.request;

import jakarta.validation.Valid;
import lombok.Data;
import org.example.client.dto.ClientDto;

@Data
public class ClientAddRequest {
    @Valid
    private ClientDto clientDto;
}

