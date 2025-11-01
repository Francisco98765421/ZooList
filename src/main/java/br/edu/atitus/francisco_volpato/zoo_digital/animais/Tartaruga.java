package br.edu.atitus.francisco_volpato.zoo_digital.animais;

import br.edu.atitus.francisco_volpato.zoo_digital.comportamentos.*;

public class Tartaruga extends Reptil implements Nadador, Corredor {

    public Tartaruga(String nome, boolean venenoso, String habitat, boolean noturno) {
        super(venenoso, habitat, noturno, nome);
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando lentamente!");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está andando lentamente!");
    }
    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está gemendo");
    }
}
