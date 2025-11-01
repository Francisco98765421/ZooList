package br.edu.atitus.francisco_volpato.zoo_digital.animais;

import br.edu.atitus.francisco_volpato.zoo_digital.comportamentos.*;

public class Tigre extends Mamifero implements Corredor, Predador {

    public Tigre(String nome, String habitat, String dieta, boolean noturno) {
        super(habitat, dieta, noturno, nome);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está rugindo: ROAAAR!");
    }
    @Override
    public void correr() {
        System.out.println(getNome() + " está correndo!");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está atacando!");
    }
}
