import java.util.ArrayList;
import java.util.List;

public class Aluno {

    private final String matricula;
    private String nome;
    private List<Nota> notas;

    public Aluno(String matricula, String nome) {
        this.matricula = matricula;
        this.nome = nome;
        this.notas = new ArrayList<>();
    }

    public void adicionarNota(Nota nota) {
        notas.add(nota);
    }

    public double calcularMedia() {
        double somaPesos = 0;
        double somaPonderada = 0;

        for (Nota n : notas) {
            somaPonderada += n.getValor() * n.getPeso();
            somaPesos += n.getPeso();
        }

        return somaPesos == 0 ? 0 : somaPonderada / somaPesos;
    }

    public String verificarSituacao() {
        double media = calcularMedia();

        if (media >= 7) return "Aprovado";
        if (media >= 5) return "Recuperação";
        return "Reprovado";
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }
}