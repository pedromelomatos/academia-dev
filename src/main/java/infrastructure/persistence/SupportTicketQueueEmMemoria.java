package infrastructure.persistence;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Queue;

import application.repositories.SupportTicketQueue;
import domain.entities.SupportTicket;
import domain.exceptions.BusinessException;

public class SupportTicketQueueEmMemoria implements SupportTicketQueue {
    private final Queue<SupportTicket> tickets = new ArrayDeque<>();

    @Override
    public void addTicket(SupportTicket ticket) {
        if (ticket == null) {
            throw new BusinessException("Ticket cannot be null.");
        }
        tickets.add(ticket);
    }

    @Override
    public Optional<SupportTicket> nextTicket() {
        return Optional.ofNullable(tickets.poll());
    }

    @Override
    public boolean isEmpty() {
        return tickets.isEmpty();
    }

    @Override
    public int size() {
        return tickets.size();
    }

    @Override
    public List<SupportTicket> findAll() {
        return new ArrayList<>(tickets);
    }
}
