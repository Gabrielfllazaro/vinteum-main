package com.example.model;

public class Carta {
    private int numero; // De 1 a 13
    private Naipe naipe;

    public Carta(int numero, Naipe naipe) {
        this.numero = numero;
        this.naipe = naipe;
    }

    // Agora retorna o valor real/matemático da carta conforme você pediu!
    public int getNumero() {
        return this.numero;
    }

    // Mantém o mapeamento para os arquivos de imagem corretos
    public String imagePath() {
        String nomeCarta;

        switch (this.numero) {
            case 1:  nomeCarta = "Ace"; break;
            case 11: nomeCarta = "Jack"; break;
            case 12: nomeCarta = "Queen"; break;
            case 13: nomeCarta = "King"; break;
            default: nomeCarta = String.valueOf(this.numero); break;
        }

        return "/com/example/classic-cards/" + nomeCarta + this.naipe + ".png";
    }

    public Naipe getNaipe() {
        return naipe;
    }
}