package com.samuel.ticketapi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;

import jakarta.validation.Valid;
import java.util.List;

import com.samuel.ticketapi.dto.*;
import com.samuel.ticketapi.model.TicketStatus;
import com.samuel.ticketapi.service.TicketService;

@RestController
@RequestMapping("/tickets")
@RequiredArgsConstructor
@CrossOrigin("*")
public class TicketController {

    private final TicketService service;

    // CREATE
    @PostMapping
    public ResponseEntity<TicketResponseDTO> create(
            @Valid @RequestBody TicketRequestDTO dto) {

        TicketResponseDTO response = service.create(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // FIND ALL
    @GetMapping
    public ResponseEntity<List<TicketResponseDTO>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // FIND BY ID
    @GetMapping("/{id}")
    public ResponseEntity<TicketResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    // UPDATE STATUS
    @PutMapping("/{id}")
    public ResponseEntity<TicketResponseDTO> updateStatus(
            @PathVariable Long id,
            @RequestParam TicketStatus status) {

        return ResponseEntity.ok(service.updateStatus(id, status));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}