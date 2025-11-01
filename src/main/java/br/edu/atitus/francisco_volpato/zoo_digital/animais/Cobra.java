package br.edu.atitus.francisco_volpato.zoo_digital.animais;

import br.edu.atitus.francisco_volpato.zoo_digital.comportamentos.*;

public class Cobra extends Reptil implements Nadador, Predador {

    public Cobra(String nome, boolean venenoso, String habitat, boolean noturno) {
        super(venenoso, habitat, noturno, nome);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está silvando");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando!");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está caçando!");
    }
}
