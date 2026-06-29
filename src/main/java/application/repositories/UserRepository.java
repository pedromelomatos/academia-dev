package application.repositories;

import java.util.List;
import java.util.Optional;

import domain.entities.Student;
import domain.entities.User;

public interface UserRepository {
    void save(User user);

    Optional<User> findByEmail(String email);

    List<User> findAll();

    List<Student> findAllStudents();
}
