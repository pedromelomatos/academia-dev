package application.usecases;

import application.repositories.UserRepository;
import domain.entities.Student;
import domain.entities.SubscriptionPlan;
import domain.entities.User;
import domain.exceptions.BusinessException;

public class AlterarPlanoAlunoUseCase {
    private final UserRepository userRepository;

    public AlterarPlanoAlunoUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Student execute(String studentEmail, SubscriptionPlan subscriptionPlan) {
        User user = userRepository.findByEmail(studentEmail)
                .orElseThrow(() -> new BusinessException("User not found: " + studentEmail));
        if (!(user instanceof Student)) {
            throw new BusinessException("Only students have subscription plans.");
        }
        Student student = (Student) user;
        student.setSubscriptionPlan(subscriptionPlan);
        userRepository.save(student);
        return student;
    }
}
