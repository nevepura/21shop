package org.example.client.dto;

import lombok.Builder;
import java.time.LocalDateTime;

@Builder
public record ClientDto(
        Integer id,
        String name,
        String surname,
        LocalDateTime birthDate,
        String fiscalCode,
        String email
) {}
