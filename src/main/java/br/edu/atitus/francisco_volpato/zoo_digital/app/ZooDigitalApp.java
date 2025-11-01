package br.edu.atitus.francisco_volpato.zoo_digital.app;

import br.edu.atitus.francisco_volpato.zoo_digital.animais.*;
import br.edu.atitus.francisco_volpato.zoo_digital.comportamentos.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ZooDigitalApp {

    private List<Animal> animais;
    private static int contadorAnimais = 0;
    private Scanner sc;

    public ZooDigitalApp() {
        animais = new ArrayList<>();
        sc = new Scanner(System.in);
        inicializarAnimais();
    }

    private void inicializarAnimais() {
        // Mamíferos
        animais.add(new Leao("Simba", "Savana", "Carnívoro", false));
        animais.add(new Tigre("Shere Khan", "Floresta", "Carnívoro", false));

        // Aves
        animais.add(new Pavao("Pavão Azul", false, "Curto", 10));
        animais.add(new Aguia("Águia Real", true, "Curvo", 80));

        // Peixes
        animais.add(new Tubarao("Tubarão Branco", "Salgada", 500, 50));
        animais.add(new Salmao("Salmão do Pacífico", "Doce", 70, 5));

        // Répteis
        animais.add(new Cobra("Cobra Rei", true, "Floresta", false));
        animais.add(new Jacare("Jacaré do Pantanal", false, "Pantanal", false));
        animais.add(new Tartaruga("Tartaruga Marinha", false, "Oceano", false));
        animais.add(new DragaoKomodo("Dragão de Komodo", false, "Ilha", false));

        contadorAnimais = animais.size();
    }

    public void executarMenu() {
        int opcao;
        do {
            System.out.println("\n=== ZOO DIGITAL ===");
            System.out.println("1 - Cadastrar Animal");
            System.out.println("2 - Listar Todos Animais");
            System.out.println("3 - Listar Animais Corredores");
            System.out.println("4 - Listar Animais Nadadores");
            System.out.println("5 - Listar Animais Voadores");
            System.out.println("6 - Listar Animais Predadores");
            System.out.println("7 - Exibir Total de Animais");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1: cadastrarAnimal(); break;
                case 2: listarTodosAnimais(); break;
                case 3: listarCorredores(); break;
                case 4: listarNadadores(); break;
                case 5: listarVoadores(); break;
                case 6: listarPredadores(); break;
                case 7: exibirTotalAnimais(); break;
                case 0: System.out.println("Saindo do Zoo Digital..."); break;
                default: System.out.println("Opção inválida!"); break;
            }

        } while (opcao != 0);
    }

    private void cadastrarAnimal() {
        System.out.println("\nEscolha o tipo de animal para cadastrar:");
        System.out.println("1 - Mamífero");
        System.out.println("2 - Ave");
        System.out.println("3 - Peixe");
        System.out.println("4 - Réptil");
        System.out.print("Opção: ");
        int tipo = sc.nextInt();
        sc.nextLine();

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Idade: ");
        int idade = sc.nextInt();
        sc.nextLine();

        Animal animal = null;

        switch (tipo) {
            case 1:
                System.out.print("Habitat: ");
                String habitatM = sc.nextLine();
                System.out.print("Dieta: ");
                String dieta = sc.nextLine();
                System.out.print("É noturno? (true/false): ");
                boolean noturnoM = sc.nextBoolean();
                sc.nextLine();
                animal = new Tigre(nome, habitatM, dieta, noturnoM);
                break;
            case 2:
                System.out.print("É migratória? (true/false): ");
                boolean migratoria = sc.nextBoolean();
                sc.nextLine();
                System.out.print("Tipo de bico: ");
                String tipoBico = sc.nextLine();
                System.out.print("Velocidade de voo (km/h): ");
                double velocidadeVoo = sc.nextDouble();
                sc.nextLine();
                animal = new Pavao(nome, migratoria, tipoBico, velocidadeVoo);
                break;
            case 3:
                System.out.print("Tipo de água (Doce/Salgada): ");
                String tipoAgua = sc.nextLine();
                System.out.print("Tamanho (cm): ");
                double tamanho = sc.nextDouble();
                System.out.print("Profundidade (m): ");
                double profundidade = sc.nextDouble();
                sc.nextLine();
                animal = new Salmao(nome, tipoAgua, tamanho, profundidade);
                break;
            case 4:
                System.out.print("Venenoso? (true/false): ");
                boolean venenoso = sc.nextBoolean();
                sc.nextLine();
                System.out.print("Habitat: ");
                String habitatR = sc.nextLine();
                System.out.print("Noturno? (true/false): ");
                boolean noturnoR = sc.nextBoolean();
                sc.nextLine();
                animal = new Cobra(nome, venenoso, habitatR, noturnoR);
                break;
            default:
                System.out.println("Tipo inválido!");
                return;
        }

        animais.add(animal);
        contadorAnimais++;
        System.out.println("Animal cadastrado com sucesso!");
    }

    private void listarTodosAnimais() {
        System.out.println("\n=== Lista de Todos os Animais ===");
        for (Animal a : animais) {
            String tipoAnimal = "";
            if (a instanceof Mamifero) tipoAnimal = "Mamífero";
            else if (a instanceof Ave) tipoAnimal = "Ave";
            else if (a instanceof Peixe) tipoAnimal = "Peixe";
            else if (a instanceof Reptil) tipoAnimal = "Répteis";

            // Polimorfismo: chamar ações específicas
            if (a instanceof Mamifero) ((Mamifero) a).emitirSom();
            else if (a instanceof Ave) ((Ave) a).cantar();
            else if (a instanceof Peixe) ((Peixe) a).saltar();
            else if (a instanceof Reptil) ((Reptil) a).emitirSom();

            System.out.println(a.getNome() + " está comendo.\n");
        }
    }

    // =====================================
    // 3 - Listar corredores
    // =====================================
    private void listarCorredores() {
        System.out.println("\n=== Animais Corredores ===");
        for (Animal a : animais) {
            if (a instanceof Corredor) {
                String tipo = getTipoAnimal(a);
                System.out.println(tipo + " | " + a.getNome() + " | " + a.getEspecie());
                ((Corredor) a).correr();
            }
        }
    }

    private void listarNadadores() {
        System.out.println("\n=== Animais Nadadores ===");
        for (Animal a : animais) {
            if (a instanceof Nadador) {
                String tipo = getTipoAnimal(a);
                System.out.println(tipo + " | " + a.getNome() + " | " + a.getEspecie());
                ((Nadador) a).nadar();
            }
        }
    }

    private void listarVoadores() {
        System.out.println("\n=== Animais Voadores ===");
        for (Animal a : animais) {
            if (a instanceof Voador) {
                String tipo = getTipoAnimal(a);
                System.out.println(tipo + " | " + a.getNome() + " | " + a.getEspecie());
                ((Voador) a).voar();
            }
        }
    }

    private void listarPredadores() {
        System.out.println("\n=== Animais Predadores ===");
        for (Animal a : animais) {
            if (a instanceof Predador) {
                String tipo = getTipoAnimal(a);
                System.out.println(tipo + " | " + a.getNome() + " | " + a.getEspecie());
                ((Predador) a).cacar();
            }
        }
    }

    private void exibirTotalAnimais() {
        System.out.println("Total de animais cadastrados: " + contadorAnimais);
    }

    private String getTipoAnimal(Animal a) {
        if (a instanceof Mamifero) return "Mamífero";
        if (a instanceof Ave) return "Ave";
        if (a instanceof Peixe) return "Peixe";
        if (a instanceof Reptil) return "Répteis";
        return "Desconhecido";
    }

    public static void main(String[] args) {
        ZooDigitalApp app = new ZooDigitalApp();
        app.executarMenu();
    }
}
