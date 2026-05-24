package org.example.client.model;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Client {
    private Integer id;
    private String name;
    private String surname;
    private LocalDateTime birthDate;
    private String fiscalCode;
    private String email;
}

