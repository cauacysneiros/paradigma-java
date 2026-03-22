
public class Main {

    public static void main(String[] args) {

        SistemaAcademico sistema = new SistemaAcademico();

        Aluno a1 = new Aluno("001", "Cauã");
        a1.adicionarNota(new Nota(8, 2));
        a1.adicionarNota(new Nota(6, 1));

        Aluno a2 = new Aluno("002", "Pedro");
        a2.adicionarNota(new Nota(4, 1));
        a2.adicionarNota(new Nota(5, 2));

        sistema.cadastrarAluno(a1);
        sistema.cadastrarAluno(a2);

        System.out.println("Ranking:");
        sistema.rankingPorMedia()
                .forEach(a ->
                        System.out.printf("%s - %.2f - %s%n",
                                a.getNome(),
                                a.calcularMedia(),
                                a.verificarSituacao())
                );

        System.out.println("\nRecuperação:");
        sistema.listarRecuperacao()
                .forEach(a -> System.out.println(a.getNome()));
    }
}