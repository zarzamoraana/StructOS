package com.structos.app.structos;

import java.io.IOException;
import java.io.InputStream;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;

public class LinealesController {

    private static final String ESTILO_ACTIVO =
            "-fx-background-color: linear-gradient(to bottom, #d9ff66, #70e000 55%, #38b000);"
            + "-fx-text-fill: #082f0a;"
            + "-fx-font-family: 'Trebuchet MS';"
            + "-fx-font-size: 12px;"
            + "-fx-font-weight: bold;"
            + "-fx-background-radius: 10;"
            + "-fx-padding: 6 14 6 14;"
            + "-fx-cursor: hand;";

    private static final String ESTILO_INACTIVO =
            "-fx-background-color: rgba(255, 255, 255, 0.75);"
            + "-fx-text-fill: #0f4c5c;"
            + "-fx-font-family: 'Trebuchet MS';"
            + "-fx-font-size: 12px;"
            + "-fx-font-weight: bold;"
            + "-fx-background-radius: 10;"
            + "-fx-border-color: rgba(255, 255, 255, 0.9);"
            + "-fx-border-radius: 10;"
            + "-fx-padding: 6 14 6 14;"
            + "-fx-cursor: hand;";

    @FXML
    private ImageView imgFondo;

    @FXML
    private Label lblTituloModulo;

    @FXML
    private Label lblSubtituloModulo;

    @FXML
    private Label lblNombreEstructura;

    @FXML
    private Label lblReglaAcceso;

    @FXML
    private Label lblRepresentacion;

    @FXML
    private TextArea txtExplicacion;

    @FXML
    private Button btnListas;

    @FXML
    private Button btnPilas;

    @FXML
    private Button btnColas;

    @FXML
    public void initialize() {
        DropShadow sombraClara = new DropShadow();
        sombraClara.setColor(Color.rgb(255, 255, 255, 0.92));
        sombraClara.setRadius(7);
        sombraClara.setSpread(0.35);

        if (lblTituloModulo != null) {
            lblTituloModulo.setStyle(
                    "-fx-font-family: '" + App.FUENTE_GRAPESODA + "';"
                    + "-fx-font-size: 32px;"
                    + "-fx-text-fill: linear-gradient(to bottom, #f7ff6b, #47FF3D);"
            );
        }

        if (lblSubtituloModulo != null) {
            lblSubtituloModulo.setEffect(sombraClara);
            lblSubtituloModulo.setStyle(
                    "-fx-font-family: '" + App.FUENTE_RAINY_HEARTS + "';"
                    + "-fx-font-size: 17px;"
                    + "-fx-font-weight: bold;"
                    + "-fx-text-fill: #0f4c5c;"
            );
        }

        if (lblNombreEstructura != null) {
            lblNombreEstructura.setStyle(
                    "-fx-font-family: 'Trebuchet MS';"
                    + "-fx-font-size: 16px;"
                    + "-fx-font-weight: bold;"
                    + "-fx-text-fill: #0f4c5c;"
            );
        }

        if (lblReglaAcceso != null) {
            lblReglaAcceso.setEffect(sombraClara);
            lblReglaAcceso.setStyle(
                    "-fx-font-family: 'Verdana';"
                    + "-fx-font-size: 11px;"
                    + "-fx-font-weight: bold;"
                    + "-fx-text-fill: #133c55;"
            );
        }

        if (lblRepresentacion != null) {
            lblRepresentacion.setEffect(sombraClara);
            lblRepresentacion.setStyle(
                    "-fx-font-family: 'Verdana';"
                    + "-fx-font-size: 12px;"
                    + "-fx-font-weight: bold;"
                    + "-fx-text-fill: #0f4c5c;"
            );
        }

        InputStream fondoStream = getClass().getResourceAsStream("/com/structos/app/structos/Fondo_aero.jpg");
        if (fondoStream != null && imgFondo != null) {
            imgFondo.setImage(new Image(fondoStream));
        }

        mostrarListas();
    }

    @FXML
    private void mostrarListas() {
        marcarBotonActivo(btnListas);
        lblNombreEstructura.setText("Arreglos y Listas (Simples / Dobles)");
        lblReglaAcceso.setText("Acceso directo por posición o recorrido por nodos");
        lblRepresentacion.setText("Representación: [10] <-> [20] <-> [30] -> null");

        txtExplicacion.setText(
                "¿Cómo funcionan?\n"
                + "• Arreglo: almacena elementos contiguos en memoria y permite acceder a cualquiera usando su índice (0, 1, 2...). Su tamaño suele ser fijo.\n"
                + "• Lista simplemente enlazada: cada nodo guarda un dato y una referencia al siguiente nodo. Facilita insertar o eliminar sin mover todo el bloque.\n"
                + "• Lista doblemente enlazada: cada nodo enlaza tanto al siguiente como al anterior, permitiendo avanzar y retroceder.\n\n"
                + "Operaciones comunes: insertar (inicio, posición o final), eliminar, buscar y recorrer."
        );
    }

    @FXML
    private void mostrarPilas() {
        marcarBotonActivo(btnPilas);
        lblNombreEstructura.setText("Pila (Stack — LIFO)");
        lblReglaAcceso.setText("Last In, First Out: el último en entrar es el primero en salir");
        lblRepresentacion.setText("Representación:  TOPE -> [30] / [20] / [10] (base)");

        txtExplicacion.setText(
                "¿Cómo funciona?\n"
                + "Una pila restringe las inserciones y eliminaciones a un único extremo llamado TOPE (top). Funciona igual que una pila de platos: colocas uno arriba y retiras siempre el que quedó encima.\n\n"
                + "Operaciones principales:\n"
                + "• Push (apilar): agrega un elemento en el tope.\n"
                + "• Pop (desapilar): extrae y devuelve el elemento del tope.\n"
                + "• Peek / Top: consulta el elemento superior sin retirarlo.\n\n"
                + "Uso típico: botón 'Deshacer' (Undo), historial de navegación y llamadas a funciones."
        );
    }

    @FXML
    private void mostrarColas() {
        marcarBotonActivo(btnColas);
        lblNombreEstructura.setText("Cola (Queue — FIFO)");
        lblReglaAcceso.setText("First In, First Out: el primero en entrar es el primero en salir");
        lblRepresentacion.setText("Representación:  SALIDA (Frente) [10] <- [20] <- [30] (Final) ENTRADA");

        txtExplicacion.setText(
                "¿Cómo funciona?\n"
                + "Una cola organiza los elementos en orden de llegada: los nuevos entran por el final (rear/back) y salen por el frente (front). Es como una fila en caja o una cola de impresión.\n\n"
                + "Operaciones principales:\n"
                + "• Enqueue (encolar): inserta un elemento al final de la cola.\n"
                + "• Dequeue (desencolar): elimina y devuelve el elemento que está al frente.\n"
                + "• Front / Peek: observa el primer elemento en turno sin sacarlo.\n\n"
                + "Uso típico: turnos de atención, colas de procesos y buffers de datos."
        );
    }

    @FXML
    private void volverMenu() {
        try {
            App.setRoot("MenuView");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void marcarBotonActivo(Button activo) {
        if (btnListas != null) {
            btnListas.setStyle(ESTILO_INACTIVO);
        }
        if (btnPilas != null) {
            btnPilas.setStyle(ESTILO_INACTIVO);
        }
        if (btnColas != null) {
            btnColas.setStyle(ESTILO_INACTIVO);
        }
        if (activo != null) {
            activo.setStyle(ESTILO_ACTIVO);
        }
    }
}