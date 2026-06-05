import java.io.*;
import java.util.*;

public class GerenciadorAlunos {
    private Aluno[] alunos;
    private int quantidade;
    private static final int LIMITE = 100;
    private static final String ARQUIVO = "alunos.txt";

    public GerenciadorAlunos() {
        alunos = new Aluno[LIMITE];
        quantidade = 0;
    }

    public void adicionarAluno(Aluno aluno) {
        if (quantidade < LIMITE) {
            alunos[quantidade] = aluno;
            quantidade++;
        } else {
            System.out.println("Limite de alunos atingido.");
        }
    }

    public void listarAlunos() {
        if (quantidade == 0) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }
        for (int i = 0; i < quantidade; i++) {
            System.out.println("Aluno " + (i + 1) + ":");
            System.out.println(alunos[i]);
            System.out.println("-------------");
        }
    }

    public void salvarEmArquivo() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARQUIVO))) {
            for (int i = 0; i < quantidade; i++) {
                pw.println(alunos[i].toLinhaArquivo());
            }
            System.out.println("Dados salvos em " + ARQUIVO);
        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo: " + e.getMessage());
        }
    }

    public void carregarDoArquivo() {
        try (Scanner sc = new Scanner(new File(ARQUIVO))) {
            quantidade = 0;
            while (sc.hasNextLine()) {
                String linha = sc.nextLine();
                String[] partes = linha.split(";");
                String nome = partes[0];
                double[] notas = new double[partes.length - 1];
                for (int i = 1; i < partes.length; i++) {
                    notas[i - 1] = Double.parseDouble(partes[i]);
                }
                Aluno aluno = new Aluno(nome, notas);
                adicionarAluno(aluno);
            }
            System.out.println("Dados carregados de " + ARQUIVO);
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo não encontrado. Nenhum dado carregado.");
        }
    }
}