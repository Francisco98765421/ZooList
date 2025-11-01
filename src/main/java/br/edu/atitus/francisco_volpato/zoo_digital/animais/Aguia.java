package br.edu.atitus.francisco_volpato.zoo_digital.animais;

import br.edu.atitus.francisco_volpato.zoo_digital.comportamentos.*;

public class Aguia extends Ave implements Voador, Predador {

    public Aguia(String nome, boolean migratoria, String tipoBico, double velocidadeVoo) {
        super(migratoria, tipoBico, velocidadeVoo, nome);
    }

    @Override
    public void voar() {
        System.out.println(getNome() + " está voando!");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está atacando!");
    }
}
