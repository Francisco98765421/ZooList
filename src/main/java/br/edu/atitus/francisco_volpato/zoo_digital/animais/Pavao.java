package br.edu.atitus.francisco_volpato.zoo_digital.animais;

import br.edu.atitus.francisco_volpato.zoo_digital.comportamentos.*;

public class Pavao extends Ave implements Corredor, Voador {

    public Pavao(String nome, boolean migratoria, String tipoBico, double velocidadeVoo) {
        super(migratoria, tipoBico, velocidadeVoo, nome);
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está correndo!");
    }

    @Override
    public void voar() {
        System.out.println(getNome() + " está voando!");
    }
}
