package application.repositories;

import java.util.List;
import java.util.Optional;

import domain.entities.SupportTicket;

public interface SupportTicketQueue {
    void addTicket(SupportTicket ticket);

    Optional<SupportTicket> nextTicket();

    boolean isEmpty();

    int size();

    List<SupportTicket> findAll();
}
