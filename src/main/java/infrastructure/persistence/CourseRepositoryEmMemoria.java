package infrastructure.persistence;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

import application.repositories.CourseRepository;
import domain.entities.Course;
import domain.enums.DifficultyLevel;
import domain.exceptions.BusinessException;

public class CourseRepositoryEmMemoria implements CourseRepository {
    private final Map<String, Course> coursesByTitle = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    @Override
    public void save(Course course) {
        if (course == null) {
            throw new BusinessException("Course cannot be null.");
        }
        coursesByTitle.put(course.getTitle(), course);
    }

    @Override
    public Optional<Course> findByTitle(String title) {
        if (title == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(coursesByTitle.get(title));
    }

    @Override
    public List<Course> findByDifficultyLevel(DifficultyLevel difficultyLevel) {
        return coursesByTitle.values().stream()
                .filter(course -> course.getDifficultyLevel() == difficultyLevel)
                .collect(Collectors.toList());
    }

    @Override
    public List<Course> findAll() {
        return new ArrayList<>(coursesByTitle.values());
    }
}
