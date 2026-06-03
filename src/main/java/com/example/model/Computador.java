package com.example.model;

public class Computador extends Jogador {

    public void verificarEstrategia() {
        // O computador para se a soma real das cartas dele passar de 16
        if (this.pontos > 16) {
            this.parar();
        }
    }
}