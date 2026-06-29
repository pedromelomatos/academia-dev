package application.usecases;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import application.repositories.CourseRepository;
import domain.entities.Course;

public class ListarCursosAtivosUseCase {
    private final CourseRepository courseRepository;

    public ListarCursosAtivosUseCase(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> execute() {
        return courseRepository.findAll().stream()
                .filter(Course::isActive)
                .sorted(Comparator.comparing(Course::getTitle))
                .collect(Collectors.toList());
    }
}
