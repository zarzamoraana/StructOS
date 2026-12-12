package com.structos.app.structos;

import java.io.IOException;
import java.io.InputStream;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;

public class SplashController {

    @FXML
    private Label lblTitulo;

    @FXML
    private ProgressBar barraProgreso;

    @FXML
    private Label lblEstado;

    @FXML
    private Button btnMenu;

    @FXML
    private ImageView imgFondo;

    @FXML
    private Label lblHola;

    @FXML
    private Label lblSubtitulo;

    @FXML
    public void initialize() {
        DropShadow sombraClara = new DropShadow();
        sombraClara.setColor(Color.rgb(255, 255, 255, 0.92));
        sombraClara.setRadius(7);
        sombraClara.setSpread(0.35);

        if (lblHola != null) {
            lblHola.setEffect(sombraClara);
        }
        if (lblSubtitulo != null) {
            lblSubtitulo.setEffect(sombraClara);
        }
        if (lblEstado != null) {
            lblEstado.setEffect(sombraClara);
        }

        if (lblTitulo != null) {
            lblTitulo.setStyle(
                    "-fx-font-family: '" + App.FUENTE_GRAPESODA + "';"
                    + "-fx-font-size: 64px;"
                    + "-fx-text-fill: linear-gradient(to bottom, #f7ff6b, #47FF3D);"
            );
        }

        InputStream fondoStream = getClass().getResourceAsStream("/com/structos/app/structos/Fondo_aero.jpg");
        if (fondoStream != null && imgFondo != null) {
            imgFondo.setImage(new Image(fondoStream));
        }

        Task<Void> tareaCarga = new Task<>() {
            @Override
            protected Void call() throws Exception {
                int totalPasos = 20;
                for (int i = 1; i <= totalPasos; i++) {
                    Thread.sleep(90);
                    updateProgress(i, totalPasos);
                    int porcentaje = (i * 100) / totalPasos;
                    updateMessage("Cargando StructOS... " + porcentaje + "%");
                }
                return null;
            }
        };

        barraProgreso.progressProperty().bind(tareaCarga.progressProperty());
        lblEstado.textProperty().bind(tareaCarga.messageProperty());

        tareaCarga.setOnSucceeded(event -> {
            lblEstado.textProperty().unbind();
            lblEstado.setText("Carga completada al 100");
            btnMenu.setVisible(true);
            btnMenu.setManaged(true);
        });

        Thread hiloCarga = new Thread(tareaCarga);
        hiloCarga.setDaemon(true);
        hiloCarga.start();
    }

    @FXML
    private void abrirMenu() {
        try {
            App.setRoot("MenuView");
        } catch (Exception e) {
            e.printStackTrace();
            if (lblEstado != null) {
                lblEstado.setText("Error al abrir el menu: " + e.getMessage());
            }
        }
    }
}