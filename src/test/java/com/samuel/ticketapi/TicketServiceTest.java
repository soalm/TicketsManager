package com.samuel.ticketapi;

import com.samuel.ticketapi.dto.TicketRequestDTO;
import com.samuel.ticketapi.model.Ticket;
import com.samuel.ticketapi.model.TicketStatus;
import com.samuel.ticketapi.repository.TicketRepository;
import com.samuel.ticketapi.service.TicketService;
import com.samuel.ticketapi.exception.ResourceNotFoundException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TicketServiceTest {

    @Mock
    private TicketRepository repository;

    @InjectMocks
    private TicketService service;

    private Ticket ticket;

    @BeforeEach
    void setup() {
        ticket = Ticket.builder()
                .id(1L)
                .title("Teste")
                .description("Descrição teste")
                .status(TicketStatus.OPEN)
                .createdAt(LocalDateTime.now())
                .build();
    }

    @Test
    void shouldCreateTicket() {
        TicketRequestDTO dto = new TicketRequestDTO();
        dto.setTitle("Teste");
        dto.setDescription("Descrição teste");

        when(repository.save(any(Ticket.class))).thenReturn(ticket);

        var response = service.create(dto);

        assertNotNull(response);
        assertEquals("Teste", response.getTitle());
        assertEquals(TicketStatus.OPEN, response.getStatus());
    }

    @Test
    void shouldFindTicketById() {
        when(repository.findById(1L)).thenReturn(Optional.of(ticket));

        var response = service.findById(1L);

        assertEquals(1L, response.getId());
    }

    @Test
    void shouldThrowExceptionWhenTicketNotFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            service.findById(1L);
        });
    }
}