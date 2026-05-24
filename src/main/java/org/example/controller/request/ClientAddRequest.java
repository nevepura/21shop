package org.example.controller.request;

import jakarta.validation.Valid;
import lombok.Data;
import org.example.dto.ClientDto;

@Data
public class ClientAddRequest {
    @Valid
    private ClientDto clientDto;
}

