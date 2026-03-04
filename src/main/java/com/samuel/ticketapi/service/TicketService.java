package com.samuel.ticketapi.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import com.samuel.ticketapi.model.*;
import com.samuel.ticketapi.repository.TicketRepository;
import com.samuel.ticketapi.exception.ResourceNotFoundException;
import com.samuel.ticketapi.dto.*;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository repository;

    // CREATE
    public TicketResponseDTO create(TicketRequestDTO dto) {

        Ticket ticket = Ticket.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .status(TicketStatus.OPEN)
                .createdAt(LocalDateTime.now())
                .build();

        Ticket saved = repository.save(ticket);

        return mapToResponse(saved);
    }

    // FIND ALL
    public List<TicketResponseDTO> findAll() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // FIND BY ID
    public TicketResponseDTO findById(Long id) {
        Ticket ticket = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket não encontrado"));

        return mapToResponse(ticket);
    }

    // UPDATE STATUS
    public TicketResponseDTO updateStatus(Long id, TicketStatus status) {
        Ticket ticket = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket não encontrado"));

        ticket.setStatus(status);

        Ticket updated = repository.save(ticket);

        return mapToResponse(updated);
    }

    // DELETE
    public void delete(Long id) {
        Ticket ticket = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket não encontrado"));

        repository.delete(ticket);
    }

    // Mapper interno
    private TicketResponseDTO mapToResponse(Ticket ticket) {
        return TicketResponseDTO.builder()
                .id(ticket.getId())
                .title(ticket.getTitle())
                .description(ticket.getDescription())
                .status(ticket.getStatus())
                .createdAt(ticket.getCreatedAt())
                .build();
    }
}