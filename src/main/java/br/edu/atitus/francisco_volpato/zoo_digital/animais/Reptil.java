package br.edu.atitus.francisco_volpato.zoo_digital.animais;

public abstract class Reptil extends Animal {
    private boolean venenoso;
    private String habitat;
    private boolean noturno;

    public Reptil(boolean venenoso, String habitat, boolean noturno, String nome) {
        super(nome, "Réptil");
        this.venenoso = venenoso;
        this.habitat = habitat;
        this.noturno = noturno;
    }

    public boolean isVenenoso() { return venenoso; }
    public void setVenenoso(boolean venenoso) { this.venenoso = venenoso; }

    public String getHabitat() { return habitat; }
    public void setHabitat(String habitat) { this.habitat = habitat; }

    public boolean isNoturno() { return noturno; }
    public void setNoturno(boolean noturno) { this.noturno = noturno; }

    public void trocarPele() {
        System.out.println(getNome() + " está trocando de pele.");
    }

    public void emitirSom() {
        System.out.println(getNome() + " está emitindo som característico do réptil.");
    }
}