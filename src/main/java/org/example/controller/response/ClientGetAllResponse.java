package org.example.controller.response;

import lombok.Data;
import org.example.dto.ClientDto;

import java.util.List;

@Data
public class ClientGetAllResponse {
    private List<ClientDto> clients;
    private int currentPage;
    private long totalItems;
    private int totalPages;
}
