package main;

import application.repositories.CourseRepository;
import application.repositories.EnrollmentRepository;
import application.repositories.UserRepository;
import domain.entities.Admin;
import domain.entities.BasicPlan;
import domain.entities.Course;
import domain.entities.Enrollment;
import domain.entities.PremiumPlan;
import domain.entities.Student;
import domain.enums.CourseStatus;
import domain.enums.DifficultyLevel;

public class InitialData {
    public void load(CourseRepository courseRepository, UserRepository userRepository,
            EnrollmentRepository enrollmentRepository) {
        Course javaClean = new Course("Java Clean Architecture",
                "Arquitetura em camadas, entidades e casos de uso com Java.",
                "Mariana Costa", 24, DifficultyLevel.INTERMEDIATE, CourseStatus.ACTIVE);
        Course streams = new Course("Java Streams e Lambdas",
                "Programacao funcional com Stream API para relatorios.",
                "Rafael Lima", 12, DifficultyLevel.BEGINNER, CourseStatus.ACTIVE);
        Course spring = new Course("Spring Boot APIs",
                "Criacao de APIs REST com boas praticas.",
                "Mariana Costa", 30, DifficultyLevel.ADVANCED, CourseStatus.INACTIVE);
        Course testing = new Course("Testes Automatizados",
                "Fundamentos de testes unitarios e integracao.",
                "Luiza Fernandes", 16, DifficultyLevel.BEGINNER, CourseStatus.ACTIVE);
        Course refactoring = new Course("Refactoring Profissional",
                "Tecnicas para melhorar codigo legado com seguranca.",
                "Carlos Souza", 20, DifficultyLevel.ADVANCED, CourseStatus.ACTIVE);

        courseRepository.save(javaClean);
        courseRepository.save(streams);
        courseRepository.save(spring);
        courseRepository.save(testing);
        courseRepository.save(refactoring);

        Admin admin = new Admin("Admin AcademiaDev", "admin@academiadev.com");
        Student ana = new Student("Ana Silva", "ana@academiadev.com", new BasicPlan());
        Student bruno = new Student("Bruno Rocha", "bruno@academiadev.com", new PremiumPlan());
        Student clara = new Student("Clara Alves", "clara@academiadev.com", new BasicPlan());

        userRepository.save(admin);
        userRepository.save(ana);
        userRepository.save(bruno);
        userRepository.save(clara);

        Enrollment anaJava = new Enrollment(ana, javaClean);
        anaJava.updateProgress(35);
        Enrollment anaStreams = new Enrollment(ana, streams);
        anaStreams.updateProgress(70);
        Enrollment brunoTesting = new Enrollment(bruno, testing);
        brunoTesting.updateProgress(50);
        Enrollment brunoRefactoring = new Enrollment(bruno, refactoring);
        brunoRefactoring.updateProgress(15);

        enrollmentRepository.save(anaJava);
        enrollmentRepository.save(anaStreams);
        enrollmentRepository.save(brunoTesting);
        enrollmentRepository.save(brunoRefactoring);
    }
}
