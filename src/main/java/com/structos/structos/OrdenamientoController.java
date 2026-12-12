package com.structos.structos;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import java.io.IOException;

public class OrdenamientoController {

    @FXML
    private TextField txtArreglo;

    @FXML
    private TextField txtBuscar;

    @FXML
    private ComboBox<String> cmbAlgoritmo;

    @FXML
    private HBox boxElementos;

    @FXML
    private Label lblResultado;

    @FXML
    private TextArea txtDetalle;

    @FXML
    public void initialize() {
        cmbAlgoritmo.getItems().setAll(
                "Inserción",
                "QuickSort",
                "Búsqueda Secuencial",
                "Búsqueda Binaria"
        );
        cmbAlgoritmo.getSelectionModel().selectFirst();
    }

    @FXML
    private void onEjecutar() {
        int[] datos = parsearArreglo(txtArreglo.getText());
        if (datos.length == 0) {
            lblResultado.setText("Ingresa al menos un número válido.");
            txtDetalle.setText("Escribe números separados por comas o espacios, por ejemplo: 14, 3, 27, 8, 1.");
            return;
        }

        String opcion = cmbAlgoritmo.getValue();
        if (opcion == null) {
            lblResultado.setText("Selecciona un algoritmo.");
            return;
        }

        switch (opcion) {
            case "Inserción": {
                int[] copia = Arrays.copyOf(datos, datos.length);
                insertionSort(copia);
                renderizarArreglo(copia, -1);
                lblResultado.setText("Ordenado con Inserción.");
                txtDetalle.setText("Arreglo ordenado: " + Arrays.toString(copia));
                break;
            }
            case "QuickSort": {
                int[] copia = Arrays.copyOf(datos, datos.length);
                quickSort(copia, 0, copia.length - 1);
                renderizarArreglo(copia, -1);
                lblResultado.setText("Ordenado con QuickSort.");
                txtDetalle.setText("Arreglo ordenado: " + Arrays.toString(copia));
                break;
            }
            case "Búsqueda Secuencial": {
                Integer objetivo = parsearEntero(txtBuscar.getText());
                if (objetivo == null) {
                    lblResultado.setText("Escribe un número a buscar.");
                    txtDetalle.setText("Ingresa un entero en el campo 'Buscar' para ejecutar la búsqueda secuencial.");
                    return;
                }
                int idx = busquedaSecuencial(datos, objetivo);
                renderizarArreglo(datos, idx);
                mostrarResultadoBusqueda("Secuencial", objetivo, idx, datos);
                break;
            }
            case "Búsqueda Binaria": {
                Integer objetivo = parsearEntero(txtBuscar.getText());
                if (objetivo == null) {
                    lblResultado.setText("Escribe un número a buscar.");
                    txtDetalle.setText("Ingresa un entero en el campo 'Buscar' para ejecutar la búsqueda binaria.");
                    return;
                }
                int[] ordenado = Arrays.copyOf(datos, datos.length);
                quickSort(ordenado, 0, ordenado.length - 1);
                int idx = busquedaBinaria(ordenado, objetivo);
                renderizarArreglo(ordenado, idx);
                mostrarResultadoBusqueda("Binaria (en arreglo ordenado)", objetivo, idx, ordenado);
                break;
            }
            default:
                lblResultado.setText("Algoritmo no reconocido.");
                break;
        }
    }

    @FXML
    private void onLimpiar() {
        txtArreglo.clear();
        txtBuscar.clear();
        if (boxElementos != null) {
            boxElementos.getChildren().clear();
        }
        if (lblResultado != null) {
            lblResultado.setText("Listo para ejecutar.");
        }
        if (txtDetalle != null) {
            txtDetalle.clear();
        }
    }

    private int[] parsearArreglo(String texto) {
        if (texto == null || texto.isBlank()) {
            return new int[0];
        }
        String[] partes = texto.split("[,\\s]+");
        List<Integer> lista = new ArrayList<>();
        for (String p : partes) {
            String limpio = p.trim();
            if (!limpio.isEmpty()) {
                try {
                    lista.add(Integer.parseInt(limpio));
                } catch (NumberFormatException ignored) {
                }
            }
        }
        return lista.stream().mapToInt(Integer::intValue).toArray();
    }

    private Integer parsearEntero(String texto) {
        if (texto == null || texto.isBlank()) {
            return null;
        }
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    private void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    private int busquedaSecuencial(int[] arr, int objetivo) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == objetivo) {
                return i;
            }
        }
        return -1;
    }

    private int busquedaBinaria(int[] arr, int objetivo) {
        int izq = 0;
        int der = arr.length - 1;
        while (izq <= der) {
            int mid = izq + (der - izq) / 2;
            if (arr[mid] == objetivo) {
                return mid;
            }
            if (arr[mid] < objetivo) {
                izq = mid + 1;
            } else {
                der = mid - 1;
            }
        }
        return -1;
    }

    private void renderizarArreglo(int[] arr, int indiceResaltado) {
        if (boxElementos == null) {
            return;
        }
        boxElementos.getChildren().clear();
        for (int i = 0; i < arr.length; i++) {
            Label chip = new Label(String.valueOf(arr[i]));
            chip.setStyle(
                    i == indiceResaltado
                            ? "-fx-background-color: #26d07c; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 14; -fx-background-radius: 10;"
                            : "-fx-background-color: rgba(255,255,255,0.85); -fx-text-fill: #084c61; -fx-font-weight: bold; -fx-padding: 10 14; -fx-background-radius: 10; -fx-border-color: #7ce0ff; -fx-border-radius: 10;"
            );
            boxElementos.getChildren().add(chip);
        }
    }
    
    @FXML
    private void onIrGrafos() throws IOException {
        App.setRoot("grafos");
    }

    private void mostrarResultadoBusqueda(String tipo, int objetivo, int idx, int[] arregloMostrado) {
        if (idx >= 0) {
            lblResultado.setText("Encontrado en índice " + idx + " (" + tipo + ").");
            txtDetalle.setText(
                    "Elemento " + objetivo + " localizado en el índice " + idx + ".\n"
                    + "Arreglo evaluado: " + Arrays.toString(arregloMostrado)
            );
        } else {
            lblResultado.setText("No encontrado (" + tipo + ").");
            txtDetalle.setText(
                    "El elemento " + objetivo + " no se encontró.\n"
                    + "Arreglo evaluado: " + Arrays.toString(arregloMostrado)
            );
        }
    }
}