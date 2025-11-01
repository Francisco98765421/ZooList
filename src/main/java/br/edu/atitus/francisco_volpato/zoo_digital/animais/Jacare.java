package br.edu.atitus.francisco_volpato.zoo_digital.animais;

import br.edu.atitus.francisco_volpato.zoo_digital.comportamentos.*;

public class Jacare extends Reptil implements Nadador, Predador, Corredor {

    public Jacare(String nome, boolean venenoso, String habitat, boolean noturno) {
        super(venenoso, habitat, noturno, nome);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está grunhindo!");
    }
    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando!");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está correndo!");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está caçando!");
    }
}
