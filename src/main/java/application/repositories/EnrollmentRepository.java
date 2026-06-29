package application.repositories;

import java.util.List;
import java.util.Optional;

import domain.entities.Course;
import domain.entities.Enrollment;
import domain.entities.Student;

public interface EnrollmentRepository {
    void save(Enrollment enrollment);

    List<Enrollment> findAll();

    List<Enrollment> findByStudent(Student student);

    List<Enrollment> findActiveByStudent(Student student);

    List<Enrollment> findActiveEnrollments();

    Optional<Enrollment> findActiveByStudentAndCourse(Student student, Course course);

    int countActiveByStudent(Student student);
}
