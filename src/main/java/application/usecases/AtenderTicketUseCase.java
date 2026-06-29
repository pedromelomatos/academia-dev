package application.usecases;

import java.util.Optional;

import application.repositories.SupportTicketQueue;
import domain.entities.Admin;
import domain.entities.SupportTicket;
import domain.entities.User;
import domain.exceptions.BusinessException;

public class AtenderTicketUseCase {
    private final SupportTicketQueue supportTicketQueue;

    public AtenderTicketUseCase(SupportTicketQueue supportTicketQueue) {
        this.supportTicketQueue = supportTicketQueue;
    }

    public Optional<SupportTicket> execute(User requester) {
        if (!(requester instanceof Admin)) {
            throw new BusinessException("Only admins can process support tickets.");
        }
        return supportTicketQueue.nextTicket();
    }
}
