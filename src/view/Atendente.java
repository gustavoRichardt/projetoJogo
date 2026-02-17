package view;

import java.util.Scanner;
import model.Jogo;

public class Atendente {

    private Scanner scanner;

    public Atendente() {
        scanner = new Scanner(System.in);
    }

    public int menu() {

        System.out.println("\n1 - Cadastrar jogo");
        System.out.println("2 - Listar jogos");
        System.out.println("3 - Buscar jogo");
        System.out.println("4 - Remover jogo");
        System.out.println("0 - Sair");
        System.out.print("\nEscolha: ");

        int op = scanner.nextInt();
        scanner.nextLine();

        return op;
    }

    public String lerNome() {
        System.out.print("\nNome do jogo: ");
        return scanner.nextLine();
    }

    public String lerGenero() {
        System.out.print("Gênero: ");
        return scanner.nextLine();
    }

    public int lerAno() {
        System.out.print("Ano: ");
        int ano = scanner.nextInt();
        scanner.nextLine();
        return ano;
    }

    public void mostrar(Jogo j) {

        System.out.println("Nome: " + j.getNome());
        System.out.println("Gênero: " + j.getGenero());
        System.out.println("Ano: " + j.getAno());
        System.out.println("-----");
    }

    public void naoEncontrado() {
        System.out.println("Jogo não encontrado.");
    }

    public void finalizar() {
        System.out.println("Sistema encerrado.");
    }
}
