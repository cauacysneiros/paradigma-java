import java.util.*;
import java.util.stream.Collectors;

public class SistemaAcademico {

    private Map<String, Aluno> alunos = new HashMap<>();

    public void cadastrarAluno(Aluno aluno) {
        if (alunos.containsKey(aluno.getMatricula())) {
            throw new IllegalArgumentException("Aluno já cadastrado.");
        }
        alunos.put(aluno.getMatricula(), aluno);
    }

    public List<Aluno> listarRecuperacao() {
        return alunos.values()
                .stream()
                .filter(a -> a.verificarSituacao().equals("Recuperação"))
                .collect(Collectors.toList());
    }

    public List<Aluno> rankingPorMedia() {
        return alunos.values()
                .stream()
                .sorted((a1, a2) ->
                        Double.compare(a2.calcularMedia(), a1.calcularMedia()))
                .collect(Collectors.toList());
    }
}