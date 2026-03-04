package com.samuel.ticketapi.dto;

import lombok.Builder;
import lombok.Getter;
import java.time.LocalDateTime;
import com.samuel.ticketapi.model.TicketStatus;

@Getter
@Builder
public class TicketResponseDTO {

    private Long id;
    private String title;
    private String description;
    private TicketStatus status;
    private LocalDateTime createdAt;
}