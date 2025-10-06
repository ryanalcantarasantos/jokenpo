package br.senai.sp.jandira.ds1t.jokenpo.model;

import java.util.Random;
import java.util.Scanner;

public class Jokenpo {

    int escolhaJogador;
    int escolhaComputador;
    String jogarNovamente;
    Scanner leitor = new Scanner(System.in);
    Random gerador = new Random();

    public void inserirDados (){

        System.out.println("----------------------------------");
        System.out.println(" ***Vamos jogar Jokenpo!***");
        System.out.println("----------------------------------");

        System.out.println(" Escolha uma opção: ");
        System.out.println("(1) Pedra");
        System.out.println("(2) Papel");
        System.out.println("(3) Tesoura");
        System.out.println("----------------------------------");
        System.out.print(" Digite a sua escolha: ");
        escolhaJogador = leitor.nextInt();

        System.out.println(" Você escolheu: " + escolhaJogador);
        System.out.println(" O Computador escolheu: " + escolhaComputador);
        escolhaComputador = gerador.nextInt(3) + 1;

        jogarJokenpo();
    }
    public void jogarJokenpo (){
        if (escolhaJogador == escolhaComputador) {
            System.out.println("***Empate!***");
        } else if (escolhaJogador == 1 && escolhaComputador == 2) {
            System.out.println("***O Computador Venceu!***");
        } else if (escolhaJogador == 1 && escolhaComputador == 3) {
            System.out.println("***Você Venceu!***");
        } else if (escolhaJogador == 2 && escolhaComputador == 1) {
            System.out.println("***Você Venceu!***");
        } else if (escolhaJogador == 2 && escolhaComputador == 3) {
            System.out.println("***O Computador Venceu!***");
        } else if (escolhaJogador == 3 && escolhaComputador == 1) {
            System.out.println("***O Computador Venceu!***");
        } else if (escolhaJogador == 3 && escolhaComputador == 2) {
            System.out.println("***Você Venceu!***");
        }
        System.out.println("----------------------------------");
        Finalizar();
    }

    public void Finalizar (){
        Scanner reiniciar = new Scanner(System.in);
        System.out.println("***Gostaria de jogar novamente? S/N*** ");
        jogarNovamente = leitor.nextLine();

        if (jogarNovamente.equalsIgnoreCase("S")) {
            inserirDados();
        } else if (jogarNovamente.equalsIgnoreCase("N")) {
            System.out.println("***Fim de Jogo!***");
        } else {
            System.out.println("***Este comando não existe, Tente novamente");
            Finalizar();
        }
    }
}

