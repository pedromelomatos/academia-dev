package infrastructure.persistence;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import application.repositories.EnrollmentRepository;
import domain.entities.Course;
import domain.entities.Enrollment;
import domain.entities.Student;
import domain.exceptions.BusinessException;

public class EnrollmentRepositoryEmMemoria implements EnrollmentRepository {
    private final List<Enrollment> enrollments = new ArrayList<>();

    @Override
    public void save(Enrollment enrollment) {
        if (enrollment == null) {
            throw new BusinessException("Enrollment cannot be null.");
        }
        if (!enrollments.contains(enrollment)) {
            enrollments.add(enrollment);
        }
    }

    @Override
    public List<Enrollment> findAll() {
        return new ArrayList<>(enrollments);
    }

    @Override
    public List<Enrollment> findByStudent(Student student) {
        return enrollments.stream()
                .filter(enrollment -> enrollment.getStudent().equals(student))
                .collect(Collectors.toList());
    }

    @Override
    public List<Enrollment> findActiveByStudent(Student student) {
        return enrollments.stream()
                .filter(enrollment -> enrollment.getStudent().equals(student))
                .filter(Enrollment::isActive)
                .collect(Collectors.toList());
    }

    @Override
    public List<Enrollment> findActiveEnrollments() {
        return enrollments.stream()
                .filter(Enrollment::isActive)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Enrollment> findActiveByStudentAndCourse(Student student, Course course) {
        return enrollments.stream()
                .filter(Enrollment::isActive)
                .filter(enrollment -> enrollment.getStudent().equals(student))
                .filter(enrollment -> enrollment.getCourse().equals(course))
                .findFirst();
    }

    @Override
    public int countActiveByStudent(Student student) {
        return (int) enrollments.stream()
                .filter(Enrollment::isActive)
                .filter(enrollment -> enrollment.getStudent().equals(student))
                .count();
    }
}
