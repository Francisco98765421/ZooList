package br.edu.atitus.francisco_volpato.zoo_digital.animais;

import br.edu.atitus.francisco_volpato.zoo_digital.comportamentos.*;

public class DragaoKomodo extends Reptil implements Corredor, Predador {

    public DragaoKomodo(String nome, boolean venenoso, String habitat, boolean noturno) {
        super(venenoso, habitat, noturno, nome);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está rosnando");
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
