package service;

import java.util.ArrayList;

import model.Jogo;
import view.Atendente;

public class EstoqueJogo {

    private ArrayList<Jogo> lista;
    private Atendente atendente;

    public EstoqueJogo(Atendente atendente) {
        this.atendente = atendente;
        lista = new ArrayList<>();
    }

    public void gerenciar(int op) {

        switch (op) {

        case 1: { // cadastrar

            String nome = atendente.lerNome();
            String genero = atendente.lerGenero();
            int ano = atendente.lerAno();

            lista.add(new Jogo(nome, genero, ano));
            break;
        }

        case 2: { // listar

            for (Jogo j : lista) {
                atendente.mostrar(j);
            }
            break;
        }

        case 3: { // buscar

            String busca = atendente.lerNome();
            boolean achou = false;

            for (Jogo j : lista) {

                if (j.getNome().equalsIgnoreCase(busca)) {
                    atendente.mostrar(j);
                    achou = true;
                }
            }

            if (!achou)
                atendente.naoEncontrado();

            break;
        }

        case 4: { // remover

            String remover = atendente.lerNome();
            boolean removido = false;

            for (int i = 0; i < lista.size(); i++) {

                if (lista.get(i).getNome()
                        .equalsIgnoreCase(remover)) {

                    lista.remove(i);
                    i--;
                    removido = true;
                }
            }

            if (!removido)
                atendente.naoEncontrado();

            break;
        }
        }
    }
}