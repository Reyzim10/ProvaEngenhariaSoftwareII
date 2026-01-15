package Biblioteca;

public class Main {
    public static void main(String[] args) {
        Livro livro = new Livro();
        Editora editora = new Editora();
        Autor autor = new Autor();
        Exemplar exemplar = new Exemplar();
        Biblioteca biblioteca = new Biblioteca();
        Usuario usuario = new Usuario();
        Reserva reserva = new Reserva();
        Emprestimo emprestimo = new Emprestimo();

        System.out.println("Teste Biblioteca: instâncias criadas com sucesso.");
        System.out.println("Livro class: " + livro.getClass().getSimpleName());
        System.out.println("Exemplar class: " + exemplar.getClass().getSimpleName());
        System.out.println("Usuario class: " + usuario.getClass().getSimpleName());
        System.out.println("Emprestimo class: " + emprestimo.getClass().getSimpleName());
    }
}
