package com.example.model;

import java.util.ArrayList;
import java.util.List;

public class Jogador {
    protected int pontos = 0;
    protected List<Carta> cartas = new ArrayList<>();
    protected boolean parou = false;

    public void receberCarta(Carta carta) {
        if (carta != null) {
            this.cartas.add(carta);
            this.pontos += carta.getNumero();
        }
    }

    public void parar() {
        this.parou = true;
    }

    public List<Carta> getCartas() {
        return cartas;
    }

    public int getPoints() { // Caso prefira usar o padrão do seu slide: getPontos
        return pontos;
    }

    public int getPontos() {
        return pontos;
    }

    public boolean isParou() {
        return parou;
    }
}