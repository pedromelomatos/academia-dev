package application.repositories;

import java.util.List;
import java.util.Optional;

import domain.entities.Course;
import domain.enums.DifficultyLevel;

public interface CourseRepository {
    void save(Course course);

    Optional<Course> findByTitle(String title);

    List<Course> findByDifficultyLevel(DifficultyLevel difficultyLevel);

    List<Course> findAll();
}
