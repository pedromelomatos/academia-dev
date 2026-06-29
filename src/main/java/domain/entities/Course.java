package domain.entities;

import domain.enums.CourseStatus;
import domain.enums.DifficultyLevel;
import domain.exceptions.BusinessException;

public class Course {
    private final String title;
    private final String description;
    private final String instructorName;
    private final int durationInHours;
    private final DifficultyLevel difficultyLevel;
    private CourseStatus status;

    public Course(String title, String description, String instructorName, int durationInHours,
            DifficultyLevel difficultyLevel, CourseStatus status) {
        if (isBlank(title)) {
            throw new BusinessException("Course title is required.");
        }
        if (isBlank(description)) {
            throw new BusinessException("Course description is required.");
        }
        if (isBlank(instructorName)) {
            throw new BusinessException("Instructor name is required.");
        }
        if (durationInHours <= 0) {
            throw new BusinessException("Duration must be greater than zero.");
        }
        if (difficultyLevel == null) {
            throw new BusinessException("Difficulty level is required.");
        }
        if (status == null) {
            throw new BusinessException("Course status is required.");
        }

        this.title = title;
        this.description = description;
        this.instructorName = instructorName;
        this.durationInHours = durationInHours;
        this.difficultyLevel = difficultyLevel;
        this.status = status;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getInstructorName() {
        return instructorName;
    }

    public int getDurationInHours() {
        return durationInHours;
    }

    public DifficultyLevel getDifficultyLevel() {
        return difficultyLevel;
    }

    public CourseStatus getStatus() {
        return status;
    }

    public void setStatus(CourseStatus status) {
        if (status == null) {
            throw new BusinessException("Course status is required.");
        }
        this.status = status;
    }

    public boolean isActive() {
        return CourseStatus.ACTIVE.equals(status);
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    @Override
    public String toString() {
        return title + " | " + difficultyLevel + " | " + status + " | " + durationInHours + "h | "
                + instructorName;
    }
}
