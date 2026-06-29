package application.usecases;

import application.repositories.CourseRepository;
import application.repositories.EnrollmentRepository;
import application.repositories.UserRepository;
import domain.entities.Course;
import domain.entities.Enrollment;
import domain.entities.Student;
import domain.entities.User;
import domain.exceptions.BusinessException;
import domain.exceptions.EnrollmentException;

public class AtualizarProgressoUseCase {
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;

    public AtualizarProgressoUseCase(UserRepository userRepository, CourseRepository courseRepository,
            EnrollmentRepository enrollmentRepository) {
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public Enrollment execute(String studentEmail, String courseTitle, int progress) {
        Student student = findStudent(studentEmail);
        Course course = courseRepository.findByTitle(courseTitle)
                .orElseThrow(() -> new BusinessException("Course not found: " + courseTitle));
        Enrollment enrollment = enrollmentRepository.findActiveByStudentAndCourse(student, course)
                .orElseThrow(() -> new EnrollmentException("Active enrollment not found."));
        enrollment.updateProgress(progress);
        enrollmentRepository.save(enrollment);
        return enrollment;
    }

    private Student findStudent(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new BusinessException("User not found: " + email));
        if (!(user instanceof Student)) {
            throw new EnrollmentException("Only students can update progress.");
        }
        return (Student) user;
    }
}
