package org.example;

import org.example.DAO.AlunoDAO;
import org.example.DAO.CursoDAO;
import org.example.DAO.MatriculaDAO;
import org.example.model.Aluno;
import org.example.model.Curso;
import org.example.model.Matricula;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("postgres");
        EntityManager em = emf.createEntityManager();
        em.close();
        emf.close();

        AlunoDAO alunoDAO = new AlunoDAO();
        CursoDAO cursoDAO = new CursoDAO();
        MatriculaDAO matriculaDAO = new MatriculaDAO();
        Scanner sc = new Scanner(System.in);

        int opcao = -1;
        while(opcao != 0){
            System.out.println("\n=== SISTEMA DE CONTROLE DE CURSOS ===");
            System.out.println("1 - Inserir Aluno");
            System.out.println("2 - Listar Alunos");
            System.out.println("3 - Buscar Aluno por E-mail");
            System.out.println("4 - Buscar Aluno por Nome");
            System.out.println("5 - Inserir Curso");
            System.out.println("6 - Listar Cursos");
            System.out.println("7 - Buscar Curso por Nome");
            System.out.println("8 - Realizar Matrícula");
            System.out.println("9 - Listar Matrículas");
            System.out.println("10 - Relatório Avançado de Enajamento (Bônus)");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = lerInteiro(sc, "Escolha uma opção: ");

            switch (opcao){
                case 1:
                    Aluno novoAluno = new Aluno();
                    System.out.println("Digite o nome do aluno: ");
                    novoAluno.setNomeAluno(sc.nextLine());
                    System.out.println("Digite o e-mail do aluno: ");
                    novoAluno.setEmailAluno(sc.nextLine());
                    novoAluno.setDataNascimentoAluno(
                            lerData(sc, "Data de nascimento (AAAA-MM-DD): ")
                    );
                    alunoDAO.cadastrarAluno(novoAluno);
                    break;
                case 2:
                    for (Aluno aluno : alunoDAO.listarAlunos()) {
                        System.out.println(aluno);
                    }
                    break;
                case 3:
                    System.out.println("Digite o email do aluno: ");
                    Aluno encontrado = alunoDAO.buscarAlunoPorEmail(sc.nextLine());
                    if (encontrado != null) {
                        System.out.println(encontrado);
                    } else {
                        System.out.println("Aluno não encontrado.");
                    }
                    break;
                case 4:
                    System.out.println("Digite o nome do aluno: ");
                    List<Aluno> alunosEncontrados = alunoDAO.buscarAlunoPorNome(sc.nextLine());
                    if (alunosEncontrados.isEmpty()) {
                        System.out.println("Nenhum aluno encontrado.");
                    } else {
                        for (Aluno aluno : alunosEncontrados) {
                            System.out.println(aluno);
                        }
                    }
                    break;
                case 5:
                    Curso novoCurso = new Curso();
                    System.out.println("Digite o nome do curso: ");
                    novoCurso.setNomeCurso(sc.nextLine());
                    System.out.println("Digite uma descrição pro novo curso: ");
                    novoCurso.setDescricaoCurso(sc.nextLine());
                    novoCurso.setCargaHoraria(
                            lerInteiro(sc, "Digite a carga horária: ")
                    );
                    cursoDAO.cadastrarCurso(novoCurso);
                    break;
                case 6:
                    for (Curso curso : cursoDAO.listarCursos()) {
                        System.out.println(curso);
                    }
                    break;
                case  7:
                    System.out.print("Digite o nome (ou parte) do curso: ");
                    List<Curso> cursos = cursoDAO.buscarCursoPorNome(sc.nextLine());
                    if (cursos.isEmpty()) {
                        System.out.println("Nenhum curso encontrado.");
                    } else  {
                        for (Curso curso : cursos) {
                            System.out.println(curso);
                        }
                    }
                    break;
                case 8:
                    Matricula mat = new Matricula();
                    Aluno aMat =  new Aluno();
                    Curso cMat = new Curso();

                    aMat.setIdAluno(lerLong(sc, "ID do aluno: "));
                    cMat.setIdCurso(lerLong(sc, "ID do curso: "));;

                    mat.setAluno(aMat);
                    mat.setCurso(cMat);
                    mat.setDataMatricula(LocalDate.now());

                    matriculaDAO.cadastrar(mat);
                    break;
                case 9:
                    for (String m : matriculaDAO.listar()){
                        System.out.println(m);
                    }
                    break;
                case 10:
                    System.out.println("\n=== RELATÓRIO DE ENGAJAMENTO POR CURSO ===");
                    List<String> relatorio = cursoDAO.gerarRelatorioEngajamento();
                    if (relatorio.isEmpty()) {
                        System.out.println("Nenhum curso cadastrado.");
                    } else {
                        for (String m : relatorio) {
                            System.out.println(m);
                        }
                    }
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    public static int lerInteiro(Scanner sc, String mensagem) {
        while (true) {
            System.out.print(mensagem);

            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido!");
            }
        }
    }

    public static long lerLong(Scanner sc, String mensagem) {
        while (true) {
            System.out.print(mensagem);

            try {
                return Long.parseLong(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Digite um ID válido!");
            }
        }
    }

    public static LocalDate lerData(Scanner sc, String mensagem) {
        while (true) {
            System.out.print(mensagem);

            try {
                LocalDate data = LocalDate.parse(sc.nextLine());

                if (data.isAfter(LocalDate.now())) {
                    System.out.println("A data não pode ser no futuro!");
                    continue;
                }

                return data;

            } catch (java.time.format.DateTimeParseException e) {
                System.out.println("Data inválida! Utilize o formato AAAA-MM-DD.");
            }
        }
    }
}