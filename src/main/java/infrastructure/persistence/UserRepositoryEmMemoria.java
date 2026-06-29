package infrastructure.persistence;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

import application.repositories.UserRepository;
import domain.entities.Student;
import domain.entities.User;
import domain.exceptions.BusinessException;

public class UserRepositoryEmMemoria implements UserRepository {
    private final Map<String, User> usersByEmail = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    @Override
    public void save(User user) {
        if (user == null) {
            throw new BusinessException("User cannot be null.");
        }
        usersByEmail.put(user.getEmail(), user);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        if (email == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(usersByEmail.get(email));
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(usersByEmail.values());
    }

    @Override
    public List<Student> findAllStudents() {
        return usersByEmail.values().stream()
                .filter(user -> user instanceof Student)
                .map(user -> (Student) user)
                .collect(Collectors.toList());
    }
}
