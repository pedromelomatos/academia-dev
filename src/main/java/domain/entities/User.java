package domain.entities;

import domain.exceptions.BusinessException;

public abstract class User {
    private final String name;
    private final String email;

    protected User(String name, String email) {
        if (isBlank(name)) {
            throw new BusinessException("Name is required.");
        }
        if (isBlank(email)) {
            throw new BusinessException("Email is required.");
        }
        this.name = name;
        this.email = email.toLowerCase();
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public abstract String getRole();

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
