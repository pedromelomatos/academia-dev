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

public class MatricularAlunoUseCase {
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;

    public MatricularAlunoUseCase(UserRepository userRepository, CourseRepository courseRepository,
            EnrollmentRepository enrollmentRepository) {
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public Enrollment execute(String studentEmail, String courseTitle) {
        Student student = findStudent(studentEmail);
        Course course = courseRepository.findByTitle(courseTitle)
                .orElseThrow(() -> new BusinessException("Course not found: " + courseTitle));

        if (!course.isActive()) {
            throw new EnrollmentException("This course is inactive and cannot receive enrollments.");
        }
        if (enrollmentRepository.findActiveByStudentAndCourse(student, course).isPresent()) {
            throw new EnrollmentException("Student is already enrolled in this course.");
        }

        int activeEnrollments = enrollmentRepository.countActiveByStudent(student);
        if (!student.canEnroll(activeEnrollments)) {
            throw new EnrollmentException("Subscription plan does not allow another active enrollment.");
        }

        Enrollment enrollment = new Enrollment(student, course);
        enrollmentRepository.save(enrollment);
        return enrollment;
    }

    private Student findStudent(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new BusinessException("User not found: " + email));
        if (!(user instanceof Student)) {
            throw new EnrollmentException("Only students can enroll in courses.");
        }
        return (Student) user;
    }
}
