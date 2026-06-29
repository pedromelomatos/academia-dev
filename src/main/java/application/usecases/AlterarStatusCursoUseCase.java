package application.usecases;

import application.repositories.CourseRepository;
import domain.entities.Course;
import domain.enums.CourseStatus;
import domain.exceptions.BusinessException;

public class AlterarStatusCursoUseCase {
    private final CourseRepository courseRepository;

    public AlterarStatusCursoUseCase(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course execute(String courseTitle, CourseStatus status) {
        Course course = courseRepository.findByTitle(courseTitle)
                .orElseThrow(() -> new BusinessException("Course not found: " + courseTitle));
        course.setStatus(status);
        courseRepository.save(course);
        return course;
    }
}
