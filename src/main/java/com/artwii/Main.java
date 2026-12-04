package com.artwii;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.NoResultException;
import javax.persistence.Persistence;
import javax.persistence.Tuple;

import com.artwii.model.*;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("course_control");

        EntityManager entityManager = entityManagerFactory.createEntityManager();

        entityManager.getTransaction().begin();

        while (true) {
            switch (mainMenu(scanner)) {
                case 1:
                    manageCourse(scanner, entityManager);
                    break;
                case 2:
                    manageStudent(scanner, entityManager);
                    break;
                case 3:
                    manageRegistration(scanner, entityManager);
                    break;
                case 4:
                    generateReport(entityManager);
                    break;
                case 0:
                    entityManager.getTransaction().commit();
                    entityManager.close();
                    entityManagerFactory.close();
                    scanner.close();
                    System.out.println("Até mais!");
                    System.exit(0);
            }
        }

    }

    public static int mainMenu(Scanner scanner) {
        System.out.println();
        System.out.println("---------Controle de Cursos---------");
        System.out.println("-Selecione uma opção para gerenciar-");
        System.out.println("1. Gerenciar cursos");
        System.out.println("2. Gerenciar alunos");
        System.out.println("3. Gerenciar matrículas");
        System.out.println("4. Gerar relatório");
        System.out.println("0. Encerrar programa");

        return readInt(0, 4, "Seleção: ", scanner);
    }

    public static void manageCourse(Scanner scanner, EntityManager entityManager) {

        while (true) {
            switch (courseMenu(scanner)) {
                case 1:
                    Course course = new Course();

                    System.out.println();
                    System.out.println("Insira o nome do curso: ");
                    String name = scanner.nextLine();
                    course.setName(name);

                    System.out.println("Insira a descrição do curso: ");
                    String description = scanner.nextLine();
                    course.setDescription(description);

                    course.setTotalHours(
                            readInt(1, 2000000000, "Insira a carga horária do curso (número inteiro): ", scanner));

                    entityManager.persist(course);
                    System.out.println();
                    System.out.println("Curso cadastrado com sucesso!");

                    break;
                case 2:
                    System.out.println();
                    List<Course> courses = entityManager.createQuery("SELECT c FROM Course c", Course.class)
                            .getResultList();
                    if (courses.size() > 0) {
                        for (int i = 0; i < courses.size(); i++) {
                            System.out.println(courses.get(i).toString());
                        }
                    } else {
                        System.out.println("Não há cursos cadastrados.");
                    }

                    break;
                case 3:
                    System.out.println();
                    System.out.println("Insira o nome (ou parte dele) do curso que deseja encontrar: ");
                    String search = scanner.nextLine();

                    List<Course> results = entityManager
                            .createQuery(
                                    "SELECT c FROM Course c WHERE LOWER(name) LIKE :name",
                                    Course.class)
                            .setParameter("name", "%" + search.toLowerCase() + "%")
                            .getResultList();
                    if (results.size() > 0) {
                        for (int i = 0; i < results.size(); i++) {
                            System.out.println(results.get(i).toString());
                        }
                    } else {
                        System.out.println("Nenhum curso encontrado.");
                    }

                    break;
                case 0:
                    return;
            }
        }
    }

    public static int courseMenu(Scanner scanner) {
        System.out.println();
        System.out.println("--Gerenciar Cursos--");
        System.out.println("-Selecione uma opção-");
        System.out.println("1. Cadastrar um curso");
        System.out.println("2. Listar cursos");
        System.out.println("3. Buscar cursos");
        System.out.println("0. Voltar");

        return readInt(0, 3, "Seleção: ", scanner);
    }

    public static void manageStudent(Scanner scanner, EntityManager entityManager) {
        while (true) {
            switch (studentMenu(scanner)) {
                case 1:
                    Student student = new Student();

                    System.out.println();
                    System.out.println("Insira o nome do aluno: ");
                    String name = scanner.nextLine();
                    student.setName(name);

                    System.out.println("Insira o email do aluno: ");
                    String email = scanner.nextLine();
                    student.setEmail(email);

                    LocalDate birthDate = null;
                    while (birthDate == null) {
                        int year = readInt(1900, LocalDate.now().getYear(), "Insira o ano de nascimento do aluno: ",
                                scanner);
                        int month = readInt(1, 12, "Insira o mês de nascimento do aluno: ", scanner);
                        int day = readInt(1, 31, "Insira o dia de nascimento do aluno: ", scanner);
                        try {
                            birthDate = LocalDate.of(year, month, day);
                            if (birthDate.isAfter(LocalDate.now())) {
                                System.out.println("A data não pode ser futura. Tente novamente!");
                                birthDate = null;
                            }
                        } catch (DateTimeException e) {
                            System.out.println("Insira uma data válida. Tente novamente!");
                        }
                    }

                    student.setBirthDate(birthDate);

                    entityManager.persist(student);
                    System.out.println();
                    System.out.println("Aluno cadastrado com sucesso!");

                    break;
                case 2:
                    System.out.println();
                    List<Student> students = entityManager.createQuery("SELECT s FROM Student s", Student.class)
                            .getResultList();
                    if (students.size() > 0) {
                        for (int i = 0; i < students.size(); i++) {
                            System.out.println(students.get(i).toString());
                        }
                    } else {
                        System.out.println("Não há alunos cadastrados.");
                    }

                    break;
                case 3:
                    System.out.println();
                    System.out.println("Insira o email (ou o início dele) do aluno que deseja encontrar: ");
                    String search = scanner.nextLine();

                    List<Student> results = entityManager
                            .createQuery(
                                    "SELECT s FROM Student s WHERE LOWER(email) LIKE :email", Student.class)
                            .setParameter("email", search.toLowerCase() + "%").getResultList();
                    if (results.size() > 0) {
                        for (int i = 0; i < results.size(); i++) {
                            System.out.println(results.get(i).toString());
                        }
                    } else {
                        System.out.println("Nenhum aluno encontrado.");
                    }

                    break;
                case 0:
                    return;
            }
        }
    }

    public static int studentMenu(Scanner scanner) {
        System.out.println();
        System.out.println("--Gerenciar Alunos--");
        System.out.println("-Selecione uma opção-");
        System.out.println("1. Cadastrar um aluno");
        System.out.println("2. Listar alunos");
        System.out.println("3. Buscar alunos pelo email");
        System.out.println("0. Voltar");

        return readInt(0, 3, "Seleção: ", scanner);
    }

    public static void manageRegistration(Scanner scanner, EntityManager entityManager) {
        while (true) {
            switch (registrationMenu(scanner)) {
                case 1:
                    Student student = getStudent(entityManager, scanner);
                    if (student == null) {
                        break;
                    }
                    Course course = getCourse(entityManager, scanner);
                    if (course == null) {
                        break;
                    }

                    Registration registration = new Registration();
                    registration.setStudent(student);
                    registration.setCourse(course);
                    registration.setRegistrationDate(LocalDate.now());

                    entityManager.persist(registration);
                    System.out.println();
                    System.out.println("Aluno matriculado com sucesso!");

                    break;
                case 2:
                    System.out.println();
                    List<Tuple> rows = entityManager.createQuery(
                            "SELECT r.id AS id, s.name AS student, c.name AS course, r.registration_date AS date FROM Registration r JOIN r.student s JOIN r.course c ORDER BY s.name",
                            Tuple.class)
                            .getResultList();
                    if (rows.size() > 0) {
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

                        for (int i = 0; i < rows.size(); i++) {
                            System.out.println("Aluno: " + rows.get(i).get("student", String.class) + " | Curso: "
                                    + rows.get(i).get("course", String.class) + " | Código da matrícula: "
                                    + rows.get(i).get("id", Long.class) + " | Data da matrícula: "
                                    + rows.get(i).get("date", LocalDate.class).format(formatter));
                        }
                    } else {
                        System.out.println("Não há matrículas cadastradas.");
                    }

                    break;
                case 0:
                    return;
            }
        }
    }

    public static int registrationMenu(Scanner scanner) {
        System.out.println();
        System.out.println("--Gerenciar Matrículas--");
        System.out.println("-Selecione uma opção-");
        System.out.println("1. Matricular um aluno");
        System.out.println("2. Listar matrículas");
        System.out.println("0. Voltar");

        return readInt(0, 2, "Seleção: ", scanner);
    }

    public static int readInt(int a, int b, String text, Scanner scanner) {
        while (true) {
            System.out.print(text);
            try {
                int option = scanner.nextInt();

                if (option >= a && option <= b) {
                    return option;
                }
                System.out.println("Inválido, insira um valor de " + a + " a " + b + ". Tente novamente!");
                System.out.println();
            } catch (InputMismatchException e) {
                System.out.println("Inválido, insira um número inteiro. Tente novamente!");
                System.out.println();
            } finally {
                scanner.nextLine();
            }
        }
    }

    public static Student getStudent(EntityManager entityManager, Scanner scanner) {
        List<Student> students = entityManager.createQuery("SELECT s FROM Student s", Student.class)
                .getResultList();
        while (true) {
            if (students.size() > 0) {
                try {
                    System.out.println();
                    System.out.println("Selecione um aluno da lista abaixo pelo código: ");
                    for (int i = 0; i < students.size(); i++) {
                        System.out.println(students.get(i).toString());
                    }
                    int studentId = readInt(1, 2000000000, "Código: ", scanner);
                    Student student = entityManager
                            .createQuery("SELECT s FROM Student s WHERE id = " + studentId, Student.class)
                            .getSingleResult();
                    return student;
                } catch (NoResultException e) {
                    System.out.println();
                    System.out.println("Insira um código de aluno válido!");
                }
            } else {
                System.out.println("Não há alunos cadastrados, portanto não é possível realizar a matrícula!");
                return null;
            }
        }
    }

    public static Course getCourse(EntityManager entityManager, Scanner scanner) {
        List<Course> courses = entityManager.createQuery("SELECT c FROM Course c", Course.class)
                .getResultList();
        while (true) {
            if (courses.size() > 0) {
                try {
                    System.out.println();
                    System.out.println("Selecione um curso da lista abaixo pelo código: ");
                    for (int i = 0; i < courses.size(); i++) {
                        System.out.println(courses.get(i).toString());
                    }
                    int courseId = readInt(1, 2000000000, "Código: ", scanner);
                    Course course = entityManager
                            .createQuery("SELECT c FROM Course c WHERE id = " + courseId, Course.class)
                            .getSingleResult();
                    return course;
                } catch (NoResultException e) {
                    System.out.println();
                    System.out.println("Insira um código de curso válido!");
                }
            } else {
                System.out.println("Não há cursos cadastrados, portanto não é possível realizar a matrícula!");
                return null;
            }
        }
    }

    public static void generateReport(EntityManager entityManager) {
        System.out.println();
        List<Course> courses = entityManager.createQuery("SELECT c FROM Course c", Course.class)
                .getResultList();
        if (courses.isEmpty()) {
            System.out.println("Não há cursos cadastrados.");
            return;
        }

        List<Tuple> rows = entityManager.createQuery(
                "SELECT c.id AS courseId, s.birth_date AS birthDate, r.registration_date AS registrationDate "
                        + "FROM Registration r JOIN r.student s JOIN r.course c",
                Tuple.class).getResultList();
        
        LocalDate today = LocalDate.now();
        LocalDate lastMonth = today.minusDays(30);

        System.out.println("---Relatório---");

        for (int i = 0; i < courses.size(); i++) {
            int totalRegistrations = 0;
            int recentRegistrations = 0;
            int ageSum = 0;
            int ageCount = 0;
            double ageAvg = 0;

            for (int j = 0; j < rows.size(); j++) {
                if (!courses.get(i).getId().equals(rows.get(j).get("courseId", Long.class))) {
                    continue;
                }

                totalRegistrations++;

                LocalDate birthDate = rows.get(j).get("birthDate", LocalDate.class);
                ageSum += (int) ChronoUnit.YEARS.between(birthDate, today);
                ageCount++;

                LocalDate registrationDate = rows.get(j).get("registrationDate", LocalDate.class);
                if (!registrationDate.isBefore(lastMonth)) {
                    recentRegistrations++;
                }
            }

            System.out.println();
            System.out.println("Curso: " + courses.get(i).getName());
            System.out.println("- Total de alunos matriculados: " + totalRegistrations);

            if (ageCount > 0) {
                ageAvg = (double) ageSum / ageCount;
            }
            System.out.println("- Média de idade: " + String.format("%.1f", ageAvg) + " anos");
            System.out.println("- Total de matrículas nos últimos 30 dias: " + recentRegistrations);
        }
    }
}