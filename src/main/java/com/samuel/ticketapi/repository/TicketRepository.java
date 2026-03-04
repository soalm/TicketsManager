package com.samuel.ticketapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.samuel.ticketapi.model.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
}