package br.edu.atitus.francisco_volpato.zoo_digital.animais;

public abstract class Peixe extends Animal {
    private String tipoAgua;
    private double tamanho;
    private double profundidade;

    public Peixe(String tipoAgua, double tamanho, double profundidade, String nome) {
        super(nome, "Peixe");
        this.tipoAgua = tipoAgua;
        this.tamanho = tamanho;
        this.profundidade = profundidade;
    }

    public String getTipoAgua() { return tipoAgua; }
    public void setTipoAgua(String tipoAgua) { this.tipoAgua = tipoAgua; }

    public double getTamanho() { return tamanho; }
    public void setTamanho(double tamanho) { this.tamanho = tamanho; }

    public double getProfundidade() { return profundidade; }
    public void setProfundidade(double profundidade) { this.profundidade = profundidade; }

    public void nadarLivre() {
        System.out.println(getNome() + " está nadando livremente.");
    }

    public void saltar() {
        System.out.println(getNome() + " está saltando fora da água.");
    }
}