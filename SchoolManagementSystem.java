import java.util.ArrayList;
import java.util.Scanner;

public class SchoolManagementSystem {
    // lista para armazenar os alunos
    private ArrayList<Student> students;
    private Scanner scanner;

    public SchoolManagementSystem() {
        students = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    public void start() {
        boolean running = true;
        while (running) {
            System.out.println("\n========== SISTEMA DE GERENCIAMENTO DE ALUNOS ==========");
            System.out.println("1. Adicionar aluno");
            System.out.println("2. Remover aluno");
            System.out.println("3. Editar aluno");
            System.out.println("4. Exibir alunos");
            System.out.println("5. Buscar aluno");
            System.out.println("6. Sair");
            System.out.println("========================================================");
            System.out.print("Escolha uma opção: ");
            
            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Limpar buffer
            } catch (Exception e) {
                System.out.println("Entrada inválida! Digite um número.");
                scanner.nextLine(); // Limpar buffer
                continue;
            }
            
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    removeStudent();
                    break;
                case 3:
                    editStudent();
                    break;
                case 4:
                    displayStudents();
                    break;
                case 5:
                    searchStudent();
                    break;
                case 6:
                    System.out.println("Encerrando o sistema...");
                    running = false;
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }
        scanner.close();
    }

    private void addStudent() {
        System.out.println("\n--- ADICIONAR ALUNO ---");
        System.out.print("Informe o nome do aluno: ");
        String name = scanner.nextLine();
        
        System.out.print("Informe o número de matrícula: ");
        String enrollment = scanner.nextLine();
        
        // Verifica se a matrícula já existe
        if (findStudentByEnrollment(enrollment) != null) {
            System.out.println("Erro: Já existe um aluno com esta matrícula!");
            return;
        }
        
        System.out.print("Informe o curso: ");
        String course = scanner.nextLine();
        
        students.add(new Student(name, enrollment, course));
        System.out.println("Aluno adicionado com sucesso!");
    }

    private void removeStudent() {
        System.out.println("\n--- REMOVER ALUNO ---");
        if (students.isEmpty()) {
            System.out.println("Não há alunos cadastrados!");
            return;
        }
        
        System.out.print("Informe o número de matrícula do aluno: ");
        String enrollment = scanner.nextLine();
        
        Student student = findStudentByEnrollment(enrollment);
        if (student != null) {
            students.remove(student);
            System.out.println("Aluno removido com sucesso!");
        } else {
            System.out.println("Aluno não encontrado!");
        }
    }

    private void editStudent() {
        System.out.println("\n--- EDITAR ALUNO ---");
        if (students.isEmpty()) {
            System.out.println("Não há alunos cadastrados!");
            return;
        }
        
        System.out.print("Informe o número de matrícula do aluno: ");
        String enrollment = scanner.nextLine();
        
        Student student = findStudentByEnrollment(enrollment);
        if (student == null) {
            System.out.println("Aluno não encontrado!");
            return;
        }
        
        System.out.println("Aluno encontrado:");
        displayStudent(student);
        
        System.out.print("\nNovo nome (deixe em branco para manter): ");
        String newName = scanner.nextLine();
        if (!newName.trim().isEmpty()) {
            student.setName(newName);
        }
        
        System.out.print("Novo curso (deixe em branco para manter): ");
        String newCourse = scanner.nextLine();
        if (!newCourse.trim().isEmpty()) {
            student.setCourse(newCourse);
        }
        
        System.out.println("Aluno atualizado com sucesso!");
    }
    
    private void searchStudent() {
        System.out.println("\n--- BUSCAR ALUNO ---");
        if (students.isEmpty()) {
            System.out.println("Não há alunos cadastrados!");
            return;
        }
        
        System.out.print("Informe o número de matrícula do aluno: ");
        String enrollment = scanner.nextLine();
        
        Student student = findStudentByEnrollment(enrollment);
        if (student != null) {
            System.out.println("\nAluno encontrado:");
            displayStudent(student);
        } else {
            System.out.println("Aluno não encontrado!");
        }
    }
    
    private void displayStudents() {
        System.out.println("\n--- LISTA DE ALUNOS ---");
        if (students.isEmpty()) {
            System.out.println("Não há alunos cadastrados!");
            return;
        }
        
        System.out.println("Total de alunos: " + students.size());
        System.out.println("---------------------------------------");
        for (int i = 0; i < students.size(); i++) {
            System.out.println("\nAluno " + (i + 1) + ":");
            displayStudent(students.get(i));
        }
        System.out.println("---------------------------------------");
    }
    
    private void displayStudent(Student student) {
        System.out.println("  Nome: " + student.getName());
        System.out.println("  Matrícula: " + student.getEnrollment());
        System.out.println("  Curso: " + student.getCourse());
    }
    
    private Student findStudentByEnrollment(String enrollment) {
        for (Student student : students) {
            if (student.getEnrollment().equals(enrollment)) {
                return student;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        SchoolManagementSystem system = new SchoolManagementSystem();
        system.start();
    }
}

class Student {
    private String name;
    private String enrollment;
    private String course;

    public Student(String name, String enrollment, String course) {
        this.name = name;
        this.enrollment = enrollment;
        this.course = course;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEnrollment() {
        return enrollment;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }
}
