package br.edu.atitus.francisco_volpato.zoo_digital.animais;

public abstract class Mamifero extends Animal {
    private String habitat;
    private String dieta;
    private boolean noturno;

    public Mamifero(String habitat, String dieta, boolean noturno, String nome) {
        super(nome, "Mamífero");
        this.habitat = habitat;
        this.dieta = dieta;
        this.noturno = noturno;
    }

    public String getHabitat() { return habitat; }
    public void setHabitat(String habitat) { this.habitat = habitat; }

    public String getDieta() { return dieta; }
    public void setDieta(String dieta) { this.dieta = dieta; }

    public boolean isNoturno() { return noturno; }
    public void setNoturno(boolean noturno) { this.noturno = noturno; }

    public abstract void emitirSom();
}
