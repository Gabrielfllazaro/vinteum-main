package com.example.model;

public class Jogo {
    protected Monte monte = new Monte();
    protected Jogador jogador = new Jogador();
    protected Computador computador = new Computador();

    public Jogo() {
        this.monte.embaralhar();
    }

    public Carta distribuiCartaParaJogador(Jogador j) {
        if (j.isParou()) {
            return null;
        }

        Carta cartaVirada = this.monte.virar();
        j.receberCarta(cartaVirada);

        // Se a carta foi para o computador, ele checa se deve parar (pontos > 16)
        if (j instanceof Computador) {
            ((Computador) j).verificarEstrategia();
        }

        return cartaVirada;
    }

    public boolean acabou() {
        // O jogo acaba se ambos pararam OU se alguém estourou 21 pontos
        boolean ambosPararam = jogador.isParou() && computador.isParou();
        boolean alguemEstourou = jogador.getPontos() > 21 || computador.getPontos() > 21;

        return ambosPararam || alguemEstourou;
    }

    public String resultado() {
        int pJogador = jogador.getPontos();
        int pComputador = computador.getPontos();

        // Ambos estouraram
        if (pJogador > 21 && pComputador > 21) {
            return "Empate (Ambos estouraram)";
        }
        // Jogador estourou
        if (pJogador > 21) {
            return "Você perdeu (Estourou 21)";
        }
        // Computador estourou
        if (pComputador > 21) {
            return "Você ganhou (Mesa estourou)";
        }
        // Ninguém estourou, ganha quem tem mais pontos (mais perto de 21)
        if (pJogador == pComputador) {
            return "Empate!";
        }
        if (pJogador > pComputador) {
            return "Você ganhou!";
        } else {
            return "Você perdeu!";
        }
    }

    public Computador getComputador() {
        return computador;
    }

    public Jogador getJogador() {
        return jogador;
    }
}