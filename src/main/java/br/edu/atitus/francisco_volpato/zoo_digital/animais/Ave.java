package br.edu.atitus.francisco_volpato.zoo_digital.animais;

public abstract class Ave extends Animal {
    private boolean migratoria;
    private String tipoBico;
    private double velocidadeVoo;

    public Ave(boolean migratoria, String tipoBico, double velocidadeVoo, String nome) {
        super(nome, "Ave");
        this.migratoria = migratoria;
        this.tipoBico = tipoBico;
        this.velocidadeVoo = velocidadeVoo;
    }

    public boolean isMigratoria() { return migratoria; }
    public void setMigratoria(boolean migratoria) { this.migratoria = migratoria; }

    public String getTipoBico() { return tipoBico; }
    public void setTipoBico(String tipoBico) { this.tipoBico = tipoBico; }

    public double getVelocidadeVoo() { return velocidadeVoo; }
    public void setVelocidadeVoo(double velocidadeVoo) { this.velocidadeVoo = velocidadeVoo; }

    public void botarOvo() {
        System.out.println(getNome() + " está botando ovos.");
    }

    public void cantar() {
        System.out.println(getNome() + " está cantando.");
    }
}