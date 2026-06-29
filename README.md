# AcademiaDev - Plataforma de Cursos Online

Projeto Java de linha de comando baseado no desafio do PDF `AcademiaDev_Clean_Architecture.pdf`.
A aplicacao simula uma plataforma de cursos online com catalogo, usuarios, planos de assinatura,
matriculas, progresso, fila de suporte FIFO, relatorios via Stream API e exportacao CSV por reflection.

## Como executar

Requisitos:

- Java JDK 8 ou superior
- Terminal PowerShell, CMD, Git Bash ou similar

No PowerShell, a partir da raiz do projeto:

```powershell
New-Item -ItemType Directory -Force out
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src/main/java/*.java)
java -cp out main.Main
```

No Linux/macOS/Git Bash:

```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src/main/java -name "*.java")
java -cp out main.Main
```

## Usuarios iniciais

Use o email para autenticar. Nao ha senha, conforme o enunciado.

| Perfil | Email |
| --- | --- |
| Admin | `admin@academiadev.com` |
| Student BasicPlan | `ana@academiadev.com` |
| Student PremiumPlan | `bruno@academiadev.com` |
| Student BasicPlan | `clara@academiadev.com` |

## Funcionalidades implementadas

- Consulta do catalogo de cursos ativos.
- Login simples por email.
- Admin:
  - ativa/inativa cursos existentes;
  - altera plano de alunos;
  - atende tickets em ordem FIFO;
  - gera relatorios e analises;
  - exporta listas para CSV com colunas escolhidas dinamicamente.
- Student:
  - matricula-se em cursos ativos;
  - consulta matriculas e progresso;
  - atualiza progresso entre 0 e 100;
  - cancela matriculas.
- Qualquer usuario:
  - abre ticket de suporte.

## Regras de negocio

- `BasicPlan` permite no maximo 3 matriculas ativas simultaneas.
- `PremiumPlan` permite matriculas ilimitadas.
- Curso `INACTIVE` nao recebe novas matriculas.
- O aluno nao pode ter duas matriculas ativas no mesmo curso.
- O progresso inicia em `0%` e so aceita valores de `0` a `100`.
- Tickets sao processados com `ArrayDeque`, garantindo FIFO.
- Relatorios usam Stream API na camada `application.usecases`.
- A exportacao CSV usa reflection em `infrastructure.utils.GenericCsvExporter`.

## Arquitetura

O projeto segue a dependencia apontando para dentro:

```text
infrastructure -> application -> domain
main -> infrastructure/application/domain
```

Estrutura principal:

```text
src/main/java
|-- domain
|   |-- entities
|   |-- enums
|   `-- exceptions
|-- application
|   |-- repositories
|   `-- usecases
|-- infrastructure
|   |-- persistence
|   |-- ui
|   `-- utils
`-- main
```

### Decisoes de design

- A camada `domain` contem entidades, enums e excecoes de negocio. Ela nao importa `application`
  nem `infrastructure`.
- A camada `application` contem os casos de uso e as interfaces de repositorio. Ela depende apenas
  do dominio e recebe os repositorios por construtor.
- A camada `infrastructure` contem detalhes externos: persistencia em memoria, console e CSV.
- `Main.java` e a raiz de composicao: instancia implementacoes concretas, cria casos de uso e injeta
  dependencias manualmente.
- `InitialData.java` popula os repositorios em memoria para validar o prototipo sem CRUD completo.

## Diagrama de Classes UML

O diagrama de classes foi entregue:

- PNG: [Diagrama de Classes.png](./Diagrama%20de%20Classes.png)


## Pacotes principais

- `domain.entities`: `Course`, `User`, `Admin`, `Student`, `SubscriptionPlan`, `BasicPlan`,
  `PremiumPlan`, `Enrollment`, `SupportTicket`.
- `domain.enums`: `DifficultyLevel`, `CourseStatus`.
- `domain.exceptions`: `BusinessException`, `EnrollmentException`.
- `application.repositories`: contratos de persistencia e fila.
- `application.usecases`: regras de aplicacao, matriculas, tickets e relatorios.
- `infrastructure.persistence`: implementacoes em memoria com `Map`, `List` e `ArrayDeque`.
- `infrastructure.ui`: menus e controller de console.
- `infrastructure.utils`: `GenericCsvExporter`.
- `main`: `Main` e `InitialData`.

## Autor: PEDRO HENRIQUE MELO MATOS (GU3065359)
