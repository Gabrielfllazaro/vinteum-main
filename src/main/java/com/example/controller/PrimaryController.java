package com.example.controller;

import com.example.model.Carta;
import com.example.model.Jogo;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

public class PrimaryController {

    @FXML private HBox mesaDoJogador;
    @FXML private HBox mesaDoComputador;
    @FXML private ImageView monte;

    @FXML private Label pontosMesa;
    @FXML private Label pontosJogador;
    @FXML private Label resultado;

    private Jogo jogo;

    public void turno() {
        if (jogo == null) return;

        // Cada rodada/clique distribui exatamente 1 carta para cada um (se não tiverem parado)
        jogo.distribuiCartaParaJogador(jogo.getJogador());
        jogo.distribuiCartaParaJogador(jogo.getComputador());

        // Atualiza os componentes visuais e as somas na tela
        atualizarTela();

        // Se alguém estourar já interrompe e mostra o resultado
        if (jogo.acabou()) {
            resultado.setText(jogo.resultado());
        }
    }

    public void atualizarTela() {
        if (jogo == null) return;

        // Mostra a soma correta dos números das cartas na tela
        pontosJogador.setText("Jogador: " + jogo.getJogador().getPontos());
        pontosMesa.setText("Mesa: " + jogo.getComputador().getPontos());

        // Limpa os HBoxes para redesenhar as cartas atuais
        mesaDoJogador.getChildren().clear();
        mesaDoComputador.getChildren().clear();

        // Desenha as cartas do jogador e da mesa
        jogo.getJogador().getCartas().forEach((carta) -> mesaDoJogador.getChildren().add(criarImagemDaCarta(carta)));
        jogo.getComputador().getCartas().forEach((carta) -> mesaDoComputador.getChildren().add(criarImagemDaCarta(carta)));
    }

    public void novoJogo() {
        jogo = new Jogo();

        mesaDoJogador.getChildren().clear();
        mesaDoComputador.getChildren().clear();
        pontosJogador.setText("Jogador: 0");
        pontosMesa.setText("Mesa: 0");
        resultado.setText("");

        // Começa a primeira rodada dando 1 carta para cada um
        turno();
    }

    public void pedirCarta() {
        // Só permite pedir carta se o jogo não tiver acabado
        if (jogo != null && !jogo.acabou()) {
            turno();
        }
    }

    public void parar() {
        if (jogo != null && !jogo.acabou()) {
            // O jogador decide parar
            jogo.getJogador().parar();

            // O computador continua comprando as cartas dele sozinho até a IA mandar parar (>16) ou estourar
            while (!jogo.acabou()) {
                jogo.distribuiCartaParaJogador(jogo.getComputador());
            }

            // Atualiza a tela com todas as cartas finais e a soma real
            atualizarTela();
            resultado.setText(jogo.resultado());
        }
    }

    private ImageView criarImagemDaCarta(Carta carta) {
        java.net.URL urlImagem = getClass().getResource(carta.imagePath());

        if (urlImagem == null) {
            System.out.println("Erro: Não encontrei a imagem em: " + carta.imagePath());
            return new ImageView();
        }

        ImageView imageView = new ImageView(urlImagem.toExternalForm());
        imageView.setFitHeight(120);
        imageView.setPreserveRatio(true);

        return imageView;
    }
}