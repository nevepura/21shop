package org.example.client.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ClientDto {
    private Integer id;
    private String name;
    private String surname;
    private LocalDateTime birthDate;
    private String fiscalCode;
    private String email;
}

