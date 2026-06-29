package domain.entities;

import domain.exceptions.EnrollmentException;

public class Enrollment {
    private final Student student;
    private final Course course;
    private int progress;
    private boolean active;

    public Enrollment(Student student, Course course) {
        if (student == null) {
            throw new EnrollmentException("Student is required.");
        }
        if (course == null) {
            throw new EnrollmentException("Course is required.");
        }
        this.student = student;
        this.course = course;
        this.progress = 0;
        this.active = true;
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public int getProgress() {
        return progress;
    }

    public boolean isActive() {
        return active;
    }

    public void updateProgress(int progress) {
        if (progress < 0 || progress > 100) {
            throw new EnrollmentException("Progress must be between 0 and 100.");
        }
        if (!active) {
            throw new EnrollmentException("Cannot update a canceled enrollment.");
        }
        this.progress = progress;
    }

    public void cancel() {
        if (!active) {
            throw new EnrollmentException("Enrollment is already canceled.");
        }
        this.active = false;
    }

    @Override
    public String toString() {
        return student.getEmail() + " -> " + course.getTitle() + " | " + progress + "% | "
                + (active ? "ACTIVE" : "CANCELED");
    }
}
