package infrastructure.ui;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

import application.usecases.AbrirTicketUseCase;
import application.usecases.AlterarPlanoAlunoUseCase;
import application.usecases.AlterarStatusCursoUseCase;
import application.usecases.AtenderTicketUseCase;
import application.usecases.AtualizarProgressoUseCase;
import application.usecases.CancelarMatriculaUseCase;
import application.usecases.ConsultarMatriculasUseCase;
import application.usecases.GerarRelatoriosUseCase;
import application.usecases.ListarCursosAtivosUseCase;
import application.usecases.LoginUseCase;
import application.usecases.MatricularAlunoUseCase;
import domain.entities.Admin;
import domain.entities.BasicPlan;
import domain.entities.Course;
import domain.entities.Enrollment;
import domain.entities.PremiumPlan;
import domain.entities.Student;
import domain.entities.SubscriptionPlan;
import domain.entities.SupportTicket;
import domain.entities.User;
import domain.enums.CourseStatus;
import domain.enums.DifficultyLevel;
import domain.exceptions.BusinessException;
import infrastructure.utils.GenericCsvExporter;

public class ConsoleController {
    private final ConsoleView view;
    private final Scanner scanner;
    private final LoginUseCase loginUseCase;
    private final ListarCursosAtivosUseCase listarCursosAtivosUseCase;
    private final AlterarStatusCursoUseCase alterarStatusCursoUseCase;
    private final AlterarPlanoAlunoUseCase alterarPlanoAlunoUseCase;
    private final MatricularAlunoUseCase matricularAlunoUseCase;
    private final ConsultarMatriculasUseCase consultarMatriculasUseCase;
    private final AtualizarProgressoUseCase atualizarProgressoUseCase;
    private final CancelarMatriculaUseCase cancelarMatriculaUseCase;
    private final AbrirTicketUseCase abrirTicketUseCase;
    private final AtenderTicketUseCase atenderTicketUseCase;
    private final GerarRelatoriosUseCase gerarRelatoriosUseCase;
    private final GenericCsvExporter csvExporter;

    public ConsoleController(ConsoleView view, Scanner scanner, LoginUseCase loginUseCase,
            ListarCursosAtivosUseCase listarCursosAtivosUseCase, AlterarStatusCursoUseCase alterarStatusCursoUseCase,
            AlterarPlanoAlunoUseCase alterarPlanoAlunoUseCase, MatricularAlunoUseCase matricularAlunoUseCase,
            ConsultarMatriculasUseCase consultarMatriculasUseCase, AtualizarProgressoUseCase atualizarProgressoUseCase,
            CancelarMatriculaUseCase cancelarMatriculaUseCase, AbrirTicketUseCase abrirTicketUseCase,
            AtenderTicketUseCase atenderTicketUseCase, GerarRelatoriosUseCase gerarRelatoriosUseCase,
            GenericCsvExporter csvExporter) {
        this.view = view;
        this.scanner = scanner;
        this.loginUseCase = loginUseCase;
        this.listarCursosAtivosUseCase = listarCursosAtivosUseCase;
        this.alterarStatusCursoUseCase = alterarStatusCursoUseCase;
        this.alterarPlanoAlunoUseCase = alterarPlanoAlunoUseCase;
        this.matricularAlunoUseCase = matricularAlunoUseCase;
        this.consultarMatriculasUseCase = consultarMatriculasUseCase;
        this.atualizarProgressoUseCase = atualizarProgressoUseCase;
        this.cancelarMatriculaUseCase = cancelarMatriculaUseCase;
        this.abrirTicketUseCase = abrirTicketUseCase;
        this.atenderTicketUseCase = atenderTicketUseCase;
        this.gerarRelatoriosUseCase = gerarRelatoriosUseCase;
        this.csvExporter = csvExporter;
    }

    public void start() {
        view.title("AcademiaDev");
        view.message("Usuarios iniciais: admin@academiadev.com, ana@academiadev.com, bruno@academiadev.com");
        boolean running = true;
        while (running) {
            User currentUser = login();
            if (currentUser == null) {
                return;
            }
            boolean logged = true;
            while (logged && running) {
                view.mainMenu(currentUser.getName(), currentUser.getRole());
                String option = scanner.nextLine();
                try {
                    switch (option) {
                        case "1":
                            view.title("Catalogo ativo");
                            view.courses(listarCursosAtivosUseCase.execute());
                            break;
                        case "2":
                            openTicket(currentUser);
                            break;
                        case "3":
                            if (currentUser instanceof Admin) {
                                adminFlow(currentUser);
                            } else if (currentUser instanceof Student) {
                                studentFlow((Student) currentUser);
                            }
                            break;
                        case "4":
                            logged = false;
                            break;
                        case "0":
                            running = false;
                            break;
                        default:
                            view.message("Opcao invalida.");
                    }
                } catch (BusinessException | IllegalArgumentException exception) {
                    view.message("Erro: " + exception.getMessage());
                }
            }
        }
        view.message("Ate logo.");
    }

    private User login() {
        while (true) {
            System.out.print("Digite seu email para login (ou 0 para sair): ");
            String email = scanner.nextLine();
            if ("0".equals(email)) {
                return null;
            }
            Optional<User> user = loginUseCase.execute(email);
            if (user.isPresent()) {
                return user.get();
            }
            view.message("Email nao encontrado.");
        }
    }

    private void adminFlow(User currentUser) {
        boolean running = true;
        while (running) {
            view.adminMenu();
            String option = scanner.nextLine();
            switch (option) {
                case "1":
                    changeCourseStatus();
                    break;
                case "2":
                    changeStudentPlan();
                    break;
                case "3":
                    processTicket(currentUser);
                    break;
                case "4":
                    reportsFlow();
                    break;
                case "5":
                    exportFlow();
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    view.message("Opcao invalida.");
            }
        }
    }

    private void studentFlow(Student student) {
        boolean running = true;
        while (running) {
            view.studentMenu();
            String option = scanner.nextLine();
            switch (option) {
                case "1":
                    enroll(student);
                    break;
                case "2":
                    view.title("Minhas matriculas");
                    view.enrollments(consultarMatriculasUseCase.execute(student.getEmail()));
                    break;
                case "3":
                    updateProgress(student);
                    break;
                case "4":
                    cancelEnrollment(student);
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    view.message("Opcao invalida.");
            }
        }
    }

    private void openTicket(User user) {
        System.out.print("Titulo: ");
        String title = scanner.nextLine();
        System.out.print("Mensagem: ");
        String message = scanner.nextLine();
        SupportTicket ticket = abrirTicketUseCase.execute(user.getEmail(), title, message);
        view.message("Ticket aberto: " + ticket);
    }

    private void changeCourseStatus() {
        System.out.print("Titulo do curso: ");
        String title = scanner.nextLine();
        System.out.print("Status (ACTIVE/INACTIVE): ");
        CourseStatus status = CourseStatus.valueOf(scanner.nextLine().trim().toUpperCase());
        Course course = alterarStatusCursoUseCase.execute(title, status);
        view.message("Status atualizado: " + course);
    }

    private void changeStudentPlan() {
        System.out.print("Email do aluno: ");
        String email = scanner.nextLine();
        System.out.print("Plano (BASIC/PREMIUM): ");
        SubscriptionPlan plan = parsePlan(scanner.nextLine());
        Student student = alterarPlanoAlunoUseCase.execute(email, plan);
        view.message("Plano atualizado: " + student);
    }

    private void processTicket(User currentUser) {
        Optional<SupportTicket> ticket = atenderTicketUseCase.execute(currentUser);
        if (ticket.isPresent()) {
            view.message("Ticket atendido: " + ticket.get());
            view.message("Mensagem: " + ticket.get().getMessage());
        } else {
            view.message("Fila vazia.");
        }
    }

    private void enroll(Student student) {
        System.out.print("Titulo do curso: ");
        String title = scanner.nextLine();
        Enrollment enrollment = matricularAlunoUseCase.execute(student.getEmail(), title);
        view.message("Matricula criada: " + enrollment);
    }

    private void updateProgress(Student student) {
        System.out.print("Titulo do curso: ");
        String title = scanner.nextLine();
        System.out.print("Novo progresso (0-100): ");
        int progress = Integer.parseInt(scanner.nextLine());
        Enrollment enrollment = atualizarProgressoUseCase.execute(student.getEmail(), title, progress);
        view.message("Progresso atualizado: " + enrollment);
    }

    private void cancelEnrollment(Student student) {
        System.out.print("Titulo do curso: ");
        String title = scanner.nextLine();
        Enrollment enrollment = cancelarMatriculaUseCase.execute(student.getEmail(), title);
        view.message("Matricula cancelada: " + enrollment);
    }

    private void reportsFlow() {
        boolean running = true;
        while (running) {
            view.reportsMenu();
            String option = scanner.nextLine();
            switch (option) {
                case "1":
                    System.out.print("Nivel (BEGINNER/INTERMEDIATE/ADVANCED): ");
                    DifficultyLevel level = DifficultyLevel.valueOf(scanner.nextLine().trim().toUpperCase());
                    view.courses(gerarRelatoriosUseCase.coursesByDifficulty(level));
                    break;
                case "2":
                    view.instructors(gerarRelatoriosUseCase.uniqueActiveInstructors());
                    break;
                case "3":
                    view.studentsByPlan(gerarRelatoriosUseCase.studentsBySubscriptionPlan());
                    break;
                case "4":
                    view.message(String.format("Media geral de progresso: %.2f%%",
                            gerarRelatoriosUseCase.averageProgress()));
                    break;
                case "5":
                    view.studentWithMostEnrollments(gerarRelatoriosUseCase.studentWithMostActiveEnrollments());
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    view.message("Opcao invalida.");
            }
        }
    }

    private void exportFlow() {
        boolean running = true;
        while (running) {
            view.exportMenu();
            String option = scanner.nextLine();
            switch (option) {
                case "1":
                    exportData(gerarRelatoriosUseCase.allCourses(), Course.class);
                    break;
                case "2":
                    exportData(gerarRelatoriosUseCase.allStudents(), Student.class);
                    break;
                case "3":
                    exportData(gerarRelatoriosUseCase.allEnrollments(), Enrollment.class);
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    view.message("Opcao invalida.");
            }
        }
    }

    private <T> void exportData(List<T> data, Class<?> type) {
        List<String> fields = csvExporter.fieldNames(type);
        view.message("Campos disponiveis: " + String.join(", ", fields));
        System.out.print("Digite as colunas separadas por virgula: ");
        List<String> columns = Arrays.stream(scanner.nextLine().split(","))
                .map(String::trim)
                .filter(value -> !value.isEmpty())
                .collect(Collectors.toList());
        view.title("CSV");
        view.message(csvExporter.export(data, columns));
    }

    private SubscriptionPlan parsePlan(String input) {
        String normalized = input.trim().toUpperCase();
        if ("BASIC".equals(normalized) || "BASICPLAN".equals(normalized)) {
            return new BasicPlan();
        }
        if ("PREMIUM".equals(normalized) || "PREMIUMPLAN".equals(normalized)) {
            return new PremiumPlan();
        }
        throw new BusinessException("Invalid subscription plan.");
    }
}
