package ao.universidade.poo.biblioteca;

public class BibliotecaApp {

    public static void main(String[] args) {

        Biblioteca Biblioteca = new Biblioteca();

        Livro l1 = new Livro(
                "Sebenta de Java",
                "Silva Sebastião",
                "973145411"
        );

        Livro l2 = new Livro(
                "POO Avançada",
                "Adelina Silva",
                "975543333"
        );

        Livro l3 = new Livro(
                "Estruturas de Dados",
                "Mbangui Massembo",
                "97811111"
        );

        biblioteca.adicionarLivro(l1);
        biblioteca.adicionarLivro(l2);
        biblioteca.adicionarLivro(l3);

        Aluno aluno = new Aluno(
                "Emanuel José",
                "2025001",
                "Engenharia Informática"
        );

        biblioteca.listarLivros();

        System.out.println("\n=== EMPRÉSTIMOS ===");

        aluno.matricularLivro(l1);
        aluno.matricularLivro(l2);

        aluno.mostrarEmprestimos();

        System.out.println("\n=== DEVOLUÇÃO ===");

        aluno.devolverLivro(l1);

        aluno.mostrarEmprestimos();

        biblioteca.listarDisponiveis();

        System.out.println("\n=== PESQUISA ===");

        Livro encontrado =
                biblioteca.buscarPorTitulo("POO Avançada");

        if (encontrado != null) {
            System.out.println("Livro encontrado:");
            System.out.println(encontrado.info());
        }
    }
}