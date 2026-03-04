package com.samuel.ticketapi.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TicketRequestDTO {

    @NotBlank(message = "Title é obrigatório")
    private String title;

    @NotBlank(message = "Description é obrigatória")
    private String description;
}