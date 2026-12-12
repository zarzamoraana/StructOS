package com.structos.app.structos;

import java.io.IOException;
import java.io.InputStream;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;

public class MenuController {

    @FXML
    private ImageView imgFondo;

    @FXML
    private Label lblTituloMenu;

    @FXML
    private Label lblSubtituloMenu;

    @FXML
    private Label lblCard1;

    @FXML
    private Label lblCard2;

    @FXML
    private Label lblCard3;

    @FXML
    private Label lblCard4;

    @FXML
    private Label lblDesc1;

    @FXML
    private Label lblDesc2;

    @FXML
    private Label lblDesc3;

    @FXML
    private Label lblDesc4;

    @FXML
    private Label lblEstadoMenu;

    @FXML
    public void initialize() {
        DropShadow sombraClara = new DropShadow();
        sombraClara.setColor(Color.rgb(255, 255, 255, 0.92));
        sombraClara.setRadius(7);
        sombraClara.setSpread(0.35);

        if (lblSubtituloMenu != null) {
            lblSubtituloMenu.setEffect(sombraClara);
            lblSubtituloMenu.setStyle(
                    "-fx-font-family: '" + App.FUENTE_RAINY_HEARTS + "';"
                    + "-fx-font-size: 18px;"
                    + "-fx-font-weight: bold;"
                    + "-fx-text-fill: #0f4c5c;"
            );
        }

        if (lblEstadoMenu != null) {
            lblEstadoMenu.setEffect(sombraClara);
            lblEstadoMenu.setStyle(
                    "-fx-font-family: 'Verdana';"
                    + "-fx-font-size: 11px;"
                    + "-fx-font-weight: bold;"
                    + "-fx-text-fill: #133c55;"
            );
        }

        if (lblTituloMenu != null) {
            lblTituloMenu.setStyle(
                    "-fx-font-family: '" + App.FUENTE_GRAPESODA + "';"
                    + "-fx-font-size: 38px;"
                    + "-fx-text-fill: linear-gradient(to bottom, #f7ff6b, #47FF3D);"
            );
        }

        String estiloTarjetaTitulo = "-fx-font-family: 'Trebuchet MS';"
                + "-fx-font-size: 15px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: #0f4c5c;";

        Label[] titulosCards = {lblCard1, lblCard2, lblCard3, lblCard4};
        for (Label lbl : titulosCards) {
            if (lbl != null) {
                lbl.setStyle(estiloTarjetaTitulo);
            }
        }

        String estiloDescripcion = "-fx-font-family: '" + App.FUENTE_RAINY_HEARTS + "';"
                + "-fx-font-size: 16px;"
                + "-fx-text-fill: #133c55;";

        Label[] descCards = {lblDesc1, lblDesc2, lblDesc3, lblDesc4};
        for (Label lbl : descCards) {
            if (lbl != null) {
                lbl.setStyle(estiloDescripcion);
                lbl.setEffect(sombraClara);
            }
        }

        InputStream fondoStream = getClass().getResourceAsStream("/com/structos/app/structos/Fondo_aero.jpg");
        if (fondoStream != null && imgFondo != null) {
            imgFondo.setImage(new Image(fondoStream));
        }
    }

    @FXML
    private void volverSplash() {
        cambiarVista("SplashView");
    }

    @FXML
    private void abrirLineales() {
        cambiarVista("LinealesView");
    }

    @FXML
    private void abrirNoLineales() {
        cambiarVista("NoLinealesView");
    }

    @FXML
    private void abrirOrdenamiento() {
        cambiarVista("BusquedaView");
    }

    @FXML
    private void abrirBusqueda() {
        cambiarVista("BusquedaView");
    }

    private void cambiarVista(String nombreFxml) {
        try {
            App.setRoot(nombreFxml);
        } catch (IOException e) {
            e.printStackTrace();
            if (lblEstadoMenu != null) {
                lblEstadoMenu.setText("Aún no existe " + nombreFxml + ".fxml");
            }
        }
    }
}