package com.example.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class    Monte {
    // Atributo solicitado pelo diagrama: lista privada de cartas
    private List<Carta> cartas = new ArrayList<>();

    // Construtor: Preenche o baralho combinando cada Naipe com os números de 1 a 13
    public Monte() {
        for (Naipe naipe : Naipe.values()) {
            for (int i = 1; i <= 13; i++) {
                cartas.add(new Carta(i, naipe));
            }
        }
    }

    // Método que embaralha a lista de cartas aleatoriamente
    public void embaralhar() {
        Collections.shuffle(cartas);
    }

    // Método que remove a primeira carta do topo do monte e a retorna
    public Carta virar() {
        if (!cartas.isEmpty()) {
            return cartas.remove(0);
        }
        return null; // Retorna null caso o baralho fique completamente vazio
    }
}