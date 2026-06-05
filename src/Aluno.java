public class Aluno {
    private String nome;
    private double[] notas;
    private double media;
    private String situacao;

    public Aluno(String nome, double[] notas) {
        this.nome = nome;
        this.notas = notas;
        calcularMedia();
        definirSituacao();
    }

    private void calcularMedia() {
        double soma = 0;
        for (double n : notas) {
            soma += n;
        }
        this.media = soma / notas.length;
    }

    private void definirSituacao() {
        if (media >= 7.0) {
            situacao = "Aprovado";
        } else if (media >= 5.0) {
            situacao = "Recuperação";
        } else {
            situacao = "Reprovado";
        }
    }

    public String getNome() {
        return nome;
    }

    public double getMedia() {
        return media;
    }

    public String getSituacao() {
        return situacao;
    }

    public double[] getNotas() {
        return notas;
    }

    public String toLinhaArquivo() {
        // Ex: Marcos;7.0;8.5;6.0
        StringBuilder sb = new StringBuilder();
        sb.append(nome);
        for (double n : notas) {
            sb.append(";").append(n);
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Nome: ").append(nome).append("\n");
        sb.append("Notas: ");
        for (int i = 0; i < notas.length; i++) {
            sb.append(notas[i]);
            if (i < notas.length - 1) sb.append(", ");
        }
        sb.append("\nMédia: ").append(String.format("%.2f", media));
        sb.append("\nSituação: ").append(situacao);
        return sb.toString();
    }
}