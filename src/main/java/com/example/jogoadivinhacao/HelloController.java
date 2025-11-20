package com.example.jogoadivinhacao;


import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.Random;

public class HelloController {

    @FXML
    private TextField txtNumero;

    @FXML
    private Label lblResultado;

    @FXML
    private Button btnVerificar;

    @FXML
    private Button btnTentarNovamente;

    private int numeroSorteado;
    private final Random random = new Random();

    @FXML
    public void initialize() {
        gerarNovoNumero();
    }

    @FXML
    private void verificarNumero() {
        String texto = txtNumero.getText().trim();

        // Verifica se o campo está vazio ou contém algo inválido
        if (texto.isEmpty()) {
            lblResultado.setText("Digite um número válido.");
            return;
        }

        int numeroDigitado;

        try {
            numeroDigitado = Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            lblResultado.setText("Digite um número válido.");
            return;
        }

        if (numeroDigitado < 1 || numeroDigitado > 10) {
            lblResultado.setText("Digite um número entre 1 e 10.");
            return;
        }

        // Verificação do acerto
        if (numeroDigitado == numeroSorteado) {
            lblResultado.setText("Acertou!");
        } else {
            lblResultado.setText("Errou! O número era " + numeroSorteado);
        }
    }

    @FXML
    private void tentarNovamente() {
        gerarNovoNumero();
        lblResultado.setText("Novo número gerado! Tente novamente.");
        txtNumero.clear();
    }

    private void gerarNovoNumero() {
        numeroSorteado = random.nextInt(10) + 1; // 1 a 10
    }
}