package br.edu.atitus.francisco_volpato.zoo_digital.animais;

import br.edu.atitus.francisco_volpato.zoo_digital.comportamentos.*;

public class Salmao extends Peixe implements Nadador {

    public Salmao(String nome, String tipoAgua, double tamanho, double profundidade) {
        super(tipoAgua, tamanho, profundidade, nome);
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando!");
    }
}
