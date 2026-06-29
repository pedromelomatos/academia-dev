package application.usecases;

import java.util.Optional;

import application.repositories.UserRepository;
import domain.entities.User;

public class LoginUseCase {
    private final UserRepository userRepository;

    public LoginUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> execute(String email) {
        return userRepository.findByEmail(email);
    }
}
