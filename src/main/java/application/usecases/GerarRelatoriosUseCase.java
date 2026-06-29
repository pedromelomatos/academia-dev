package application.usecases;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import application.repositories.CourseRepository;
import application.repositories.EnrollmentRepository;
import application.repositories.UserRepository;
import domain.entities.Course;
import domain.entities.Enrollment;
import domain.entities.Student;
import domain.enums.DifficultyLevel;

public class GerarRelatoriosUseCase {
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;
    private final EnrollmentRepository enrollmentRepository;

    public GerarRelatoriosUseCase(CourseRepository courseRepository, UserRepository userRepository,
            EnrollmentRepository enrollmentRepository) {
        this.courseRepository = courseRepository;
        this.userRepository = userRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public List<Course> coursesByDifficulty(DifficultyLevel difficultyLevel) {
        return courseRepository.findAll().stream()
                .filter(course -> course.getDifficultyLevel() == difficultyLevel)
                .sorted(Comparator.comparing(Course::getTitle))
                .collect(Collectors.toList());
    }

    public Set<String> uniqueActiveInstructors() {
        return courseRepository.findAll().stream()
                .filter(Course::isActive)
                .map(Course::getInstructorName)
                .collect(Collectors.toSet());
    }

    public Map<String, List<Student>> studentsBySubscriptionPlan() {
        return userRepository.findAllStudents().stream()
                .collect(Collectors.groupingBy(student -> student.getSubscriptionPlan().getName()));
    }

    public double averageProgress() {
        return enrollmentRepository.findAll().stream()
                .mapToInt(Enrollment::getProgress)
                .average()
                .orElse(0.0);
    }

    public Optional<Student> studentWithMostActiveEnrollments() {
        Map<Student, Long> totals = enrollmentRepository.findActiveEnrollments().stream()
                .collect(Collectors.groupingBy(Enrollment::getStudent, Collectors.counting()));

        return totals.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);
    }

    public List<Course> allCourses() {
        return courseRepository.findAll();
    }

    public List<Student> allStudents() {
        return userRepository.findAllStudents();
    }

    public List<Enrollment> allEnrollments() {
        return enrollmentRepository.findAll();
    }
}
