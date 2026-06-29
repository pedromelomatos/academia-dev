package application.usecases;

import java.util.concurrent.atomic.AtomicLong;

import application.repositories.SupportTicketQueue;
import application.repositories.UserRepository;
import domain.entities.SupportTicket;
import domain.entities.User;
import domain.exceptions.BusinessException;

public class AbrirTicketUseCase {
    private final UserRepository userRepository;
    private final SupportTicketQueue supportTicketQueue;
    private final AtomicLong sequence = new AtomicLong(1);

    public AbrirTicketUseCase(UserRepository userRepository, SupportTicketQueue supportTicketQueue) {
        this.userRepository = userRepository;
        this.supportTicketQueue = supportTicketQueue;
    }

    public SupportTicket execute(String userEmail, String title, String message) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new BusinessException("User not found: " + userEmail));
        SupportTicket ticket = new SupportTicket(sequence.getAndIncrement(), user, title, message);
        supportTicketQueue.addTicket(ticket);
        return ticket;
    }
}
