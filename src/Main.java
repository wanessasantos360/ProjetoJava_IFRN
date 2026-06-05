import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GerenciadorAlunos gerenciador = new GerenciadorAlunos();

        int opcao;
        do {
            System.out.println("===== SISTEMA DE GERENCIAMENTO DE NOTAS =====");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Listar alunos");
            System.out.println("3 - Salvar em arquivo");
            System.out.println("4 - Carregar do arquivo");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            opcao = sc.nextInt();
            sc.nextLine(); // limpar quebra de linha

            switch (opcao) {
                case 1:
                    System.out.print("Nome do aluno: ");
                    String nome = sc.nextLine();
                    System.out.print("Quantas notas deseja informar? ");
                    int qtdeNotas = sc.nextInt();
                    double[] notas = new double[qtdeNotas];
                    for (int i = 0; i < qtdeNotas; i++) {
                        System.out.print("Nota " + (i + 1) + ": ");
                        notas[i] = sc.nextDouble();
                    }
                    sc.nextLine(); // limpar buffer
                    Aluno aluno = new Aluno(nome, notas);
                    gerenciador.adicionarAluno(aluno);
                    System.out.println("Aluno cadastrado com sucesso!");
                    break;

                case 2:
                    gerenciador.listarAlunos();
                    break;

                case 3:
                    gerenciador.salvarEmArquivo();
                    break;

                case 4:
                    gerenciador.carregarDoArquivo();
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

            System.out.println();

        } while (opcao != 0);

        sc.close();
    }
}