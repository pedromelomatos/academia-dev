package infrastructure.ui;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import domain.entities.Course;
import domain.entities.Enrollment;
import domain.entities.Student;

public class ConsoleView {
    public void title(String text) {
        System.out.println();
        System.out.println("=== " + text + " ===");
    }

    public void message(String text) {
        System.out.println(text);
    }

    public void mainMenu(String userName, String role) {
        title("AcademiaDev - " + userName + " (" + role + ")");
        System.out.println("1 - Consultar catalogo de cursos ativos");
        System.out.println("2 - Abrir ticket de suporte");
        System.out.println("3 - Operacoes do perfil");
        System.out.println("4 - Trocar usuario");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");
    }

    public void adminMenu() {
        title("Operacoes de Admin");
        System.out.println("1 - Ativar/inativar curso");
        System.out.println("2 - Alterar plano de aluno");
        System.out.println("3 - Atender proximo ticket");
        System.out.println("4 - Gerar relatorios");
        System.out.println("5 - Exportar dados para CSV");
        System.out.println("0 - Voltar");
        System.out.print("Escolha: ");
    }

    public void studentMenu() {
        title("Operacoes de Student");
        System.out.println("1 - Matricular-se em curso");
        System.out.println("2 - Consultar matriculas");
        System.out.println("3 - Atualizar progresso");
        System.out.println("4 - Cancelar matricula");
        System.out.println("0 - Voltar");
        System.out.print("Escolha: ");
    }

    public void reportsMenu() {
        title("Relatorios");
        System.out.println("1 - Cursos por nivel");
        System.out.println("2 - Instrutores unicos de cursos ativos");
        System.out.println("3 - Alunos agrupados por plano");
        System.out.println("4 - Media geral de progresso");
        System.out.println("5 - Aluno com mais matriculas ativas");
        System.out.println("0 - Voltar");
        System.out.print("Escolha: ");
    }

    public void exportMenu() {
        title("Exportacao CSV");
        System.out.println("1 - Courses");
        System.out.println("2 - Students");
        System.out.println("3 - Enrollments");
        System.out.println("0 - Voltar");
        System.out.print("Escolha: ");
    }

    public void courses(List<Course> courses) {
        if (courses.isEmpty()) {
            message("Nenhum curso encontrado.");
            return;
        }
        courses.forEach(course -> message("- " + course));
    }

    public void enrollments(List<Enrollment> enrollments) {
        if (enrollments.isEmpty()) {
            message("Nenhuma matricula encontrada.");
            return;
        }
        enrollments.forEach(enrollment -> message("- " + enrollment));
    }

    public void instructors(Set<String> instructors) {
        if (instructors.isEmpty()) {
            message("Nenhum instrutor encontrado.");
            return;
        }
        instructors.stream().sorted().forEach(instructor -> message("- " + instructor));
    }

    public void studentsByPlan(Map<String, List<Student>> studentsByPlan) {
        if (studentsByPlan.isEmpty()) {
            message("Nenhum aluno encontrado.");
            return;
        }
        studentsByPlan.forEach((plan, students) -> {
            message(plan + ":");
            students.forEach(student -> message("  - " + student.getName() + " <" + student.getEmail() + ">"));
        });
    }

    public void studentWithMostEnrollments(Optional<Student> student) {
        if (student.isPresent()) {
            Student value = student.get();
            message(value.getName() + " <" + value.getEmail() + ">");
        } else {
            message("Nenhuma matricula ativa encontrada.");
        }
    }
}
