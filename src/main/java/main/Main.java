package main;

import java.util.Scanner;

import application.repositories.CourseRepository;
import application.repositories.EnrollmentRepository;
import application.repositories.SupportTicketQueue;
import application.repositories.UserRepository;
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
import infrastructure.persistence.CourseRepositoryEmMemoria;
import infrastructure.persistence.EnrollmentRepositoryEmMemoria;
import infrastructure.persistence.SupportTicketQueueEmMemoria;
import infrastructure.persistence.UserRepositoryEmMemoria;
import infrastructure.ui.ConsoleController;
import infrastructure.ui.ConsoleView;
import infrastructure.utils.GenericCsvExporter;

public class Main {
    public static void main(String[] args) {
        CourseRepository courseRepository = new CourseRepositoryEmMemoria();
        UserRepository userRepository = new UserRepositoryEmMemoria();
        EnrollmentRepository enrollmentRepository = new EnrollmentRepositoryEmMemoria();
        SupportTicketQueue supportTicketQueue = new SupportTicketQueueEmMemoria();

        new InitialData().load(courseRepository, userRepository, enrollmentRepository);

        LoginUseCase loginUseCase = new LoginUseCase(userRepository);
        ListarCursosAtivosUseCase listarCursosAtivosUseCase = new ListarCursosAtivosUseCase(courseRepository);
        AlterarStatusCursoUseCase alterarStatusCursoUseCase = new AlterarStatusCursoUseCase(courseRepository);
        AlterarPlanoAlunoUseCase alterarPlanoAlunoUseCase = new AlterarPlanoAlunoUseCase(userRepository);
        MatricularAlunoUseCase matricularAlunoUseCase = new MatricularAlunoUseCase(userRepository, courseRepository,
                enrollmentRepository);
        ConsultarMatriculasUseCase consultarMatriculasUseCase = new ConsultarMatriculasUseCase(userRepository,
                enrollmentRepository);
        AtualizarProgressoUseCase atualizarProgressoUseCase = new AtualizarProgressoUseCase(userRepository,
                courseRepository, enrollmentRepository);
        CancelarMatriculaUseCase cancelarMatriculaUseCase = new CancelarMatriculaUseCase(userRepository,
                courseRepository, enrollmentRepository);
        AbrirTicketUseCase abrirTicketUseCase = new AbrirTicketUseCase(userRepository, supportTicketQueue);
        AtenderTicketUseCase atenderTicketUseCase = new AtenderTicketUseCase(supportTicketQueue);
        GerarRelatoriosUseCase gerarRelatoriosUseCase = new GerarRelatoriosUseCase(courseRepository, userRepository,
                enrollmentRepository);

        ConsoleController controller = new ConsoleController(
                new ConsoleView(),
                new Scanner(System.in),
                loginUseCase,
                listarCursosAtivosUseCase,
                alterarStatusCursoUseCase,
                alterarPlanoAlunoUseCase,
                matricularAlunoUseCase,
                consultarMatriculasUseCase,
                atualizarProgressoUseCase,
                cancelarMatriculaUseCase,
                abrirTicketUseCase,
                atenderTicketUseCase,
                gerarRelatoriosUseCase,
                new GenericCsvExporter());

        controller.start();
    }
}
