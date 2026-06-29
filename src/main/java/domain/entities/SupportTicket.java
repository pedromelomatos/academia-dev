package domain.entities;

import java.time.LocalDateTime;

import domain.exceptions.BusinessException;

public class SupportTicket {
    private final long id;
    private final User author;
    private final String title;
    private final String message;
    private final LocalDateTime createdAt;

    public SupportTicket(long id, User author, String title, String message) {
        if (author == null) {
            throw new BusinessException("Ticket author is required.");
        }
        if (isBlank(title)) {
            throw new BusinessException("Ticket title is required.");
        }
        if (isBlank(message)) {
            throw new BusinessException("Ticket message is required.");
        }
        this.id = id;
        this.author = author;
        this.title = title;
        this.message = message;
        this.createdAt = LocalDateTime.now();
    }

    public long getId() {
        return id;
    }

    public User getAuthor() {
        return author;
    }

    public String getTitle() {
        return title;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    @Override
    public String toString() {
        return "#" + id + " | " + title + " | " + author.getEmail() + " | " + createdAt;
    }
}
