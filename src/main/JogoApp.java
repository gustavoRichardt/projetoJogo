package main;

import service.EstoqueJogo;
import view.Atendente;

public class JogoApp {

    public static void main(String[] args) {

        Atendente atendente = new Atendente();
        EstoqueJogo estoque = new EstoqueJogo(atendente);

        int op;

        do {

            op = atendente.menu();
            estoque.gerenciar(op);

        } while (op != 0);

        atendente.finalizar();
    }
}
