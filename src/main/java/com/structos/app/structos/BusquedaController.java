package com.structos.app.structos;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;

public class BusquedaController {

    @FXML private ImageView imgFondo;
    @FXML private Label lblTitulo;
    @FXML private Label lblSubtitulo;
    @FXML private Label lblArreglo;
    @FXML private Label lblObjetivo;
    @FXML private Label lblAlgoritmo;
    @FXML private Label lblResumen;
    @FXML private TextField txtArreglo;
    @FXML private TextField txtObjetivo;
    @FXML private ComboBox<String> cmbAlgoritmo;
    @FXML private Button btnBuscar;
    @FXML private Button btnLimpiar;
    @FXML private Button btnVolverMenu;
    @FXML private TextArea txtPasos;

    @FXML
    public void initialize() {
        cmbAlgoritmo.getItems().addAll("Búsqueda Lineal", "Búsqueda Binaria");
        cmbAlgoritmo.setValue("Búsqueda Lineal");

        aplicarEstilos();
        cargarFondo();
    }

    private void aplicarEstilos() {
        DropShadow sombra = new DropShadow();
        sombra.setColor(Color.rgb(255, 255, 255, 0.85));
        sombra.setRadius(4);

        lblTitulo.setStyle(
            "-fx-font-family: '" + App.FUENTE_GRAPESODA + "';"
            + "-fx-font-size: 28px;"
            + "-fx-font-weight: bold;"
            + "-fx-text-fill: #239b18;"
        );
        lblTitulo.setEffect(sombra);

        String estiloEtiqueta =
            "-fx-font-family: '" + App.FUENTE_RAINY_HEARTS + "';"
            + "-fx-font-size: 16px;"
            + "-fx-font-weight: bold;"
            + "-fx-text-fill: #133555;";

        lblSubtitulo.setStyle(estiloEtiqueta);
        lblArreglo.setStyle(estiloEtiqueta);
        lblObjetivo.setStyle(estiloEtiqueta);
        lblAlgoritmo.setStyle(estiloEtiqueta);
        lblResumen.setStyle(estiloEtiqueta);

        txtPasos.setStyle(
            "-fx-font-family: '" + App.FUENTE_RAINY_HEARTS + "';"
            + "-fx-font-size: 15px;"
            + "-fx-text-fill: #133555;"
        );
    }

    private void cargarFondo() {
        InputStream fondoStream = getClass().getResourceAsStream("/com/structos/app/structos/Fondo_aero.jpg");
        if (fondoStream != null && imgFondo != null) {
            imgFondo.setImage(new Image(fondoStream));
        }
    }

    @FXML
    private void ejecutarBusqueda() {
        txtPasos.clear();

        String textoArreglo = txtArreglo.getText() == null ? "" : txtArreglo.getText().trim();
        String textoObjetivo = txtObjetivo.getText() == null ? "" : txtObjetivo.getText().trim();

        if (textoArreglo.isEmpty()) {
            lblResumen.setText("Resultado: ingresa al menos un número en el arreglo.");
            return;
        }

        int objetivo;
        try {
            objetivo = Integer.parseInt(textoObjetivo);
        } catch (NumberFormatException ex) {
            lblResumen.setText("Resultado: el valor a buscar debe ser un número entero.");
            return;
        }

        int[] numeros;
        try {
            String[] partes = textoArreglo.split(",");
            numeros = new int[partes.length];
            for (int i = 0; i < partes.length; i++) {
                numeros[i] = Integer.parseInt(partes[i].trim());
            }
        } catch (NumberFormatException ex) {
            lblResumen.setText("Resultado: revisa que todos los elementos separados por coma sean enteros.");
            return;
        }

        String algoritmo = cmbAlgoritmo.getValue();
        AlgoritmosBusqueda.ResultadoBusqueda resultado;

        if ("Búsqueda Binaria".equals(algoritmo)) {
            int[] ordenado = AlgoritmosBusqueda.ordenarCopia(numeros);
            txtPasos.appendText("Arreglo ordenado para búsqueda binaria: " + Arrays.toString(ordenado) + "\n\n");
            resultado = AlgoritmosBusqueda.busquedaBinaria(ordenado, objetivo);
        } else {
            txtPasos.appendText("Arreglo evaluado: " + Arrays.toString(numeros) + "\n\n");
            resultado = AlgoritmosBusqueda.busquedaLineal(numeros, objetivo);
        }

        for (String paso : resultado.getPasos()) {
            txtPasos.appendText("• " + paso + "\n");
        }

        if (resultado.encontrado()) {
            lblResumen.setText(
                "Resultado: encontrado en índice " + resultado.getIndice()
                + " (" + resultado.getComparaciones() + " comparaciones)"
            );
        } else {
            lblResumen.setText(
                "Resultado: no encontrado (" + resultado.getComparaciones() + " comparaciones)"
            );
        }
    }

    @FXML
    private void limpiar() {
        txtArreglo.clear();
        txtObjetivo.clear();
        txtPasos.clear();
        lblResumen.setText("Resultado: espera una búsqueda");
    }

    @FXML
    private void volverMenu() {
        try {
            App.setRoot("MenuView");
        } catch (IOException e) {
            System.err.println("Error al regresar al menú: " + e.getMessage());
        }
    }
}