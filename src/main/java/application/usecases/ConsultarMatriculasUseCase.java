package application.usecases;

import java.util.List;

import application.repositories.EnrollmentRepository;
import application.repositories.UserRepository;
import domain.entities.Enrollment;
import domain.entities.Student;
import domain.entities.User;
import domain.exceptions.BusinessException;

public class ConsultarMatriculasUseCase {
    private final UserRepository userRepository;
    private final EnrollmentRepository enrollmentRepository;

    public ConsultarMatriculasUseCase(UserRepository userRepository, EnrollmentRepository enrollmentRepository) {
        this.userRepository = userRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public List<Enrollment> execute(String studentEmail) {
        User user = userRepository.findByEmail(studentEmail)
                .orElseThrow(() -> new BusinessException("User not found: " + studentEmail));
        if (!(user instanceof Student)) {
            throw new BusinessException("Only students have enrollments.");
        }
        return enrollmentRepository.findByStudent((Student) user);
    }
}
