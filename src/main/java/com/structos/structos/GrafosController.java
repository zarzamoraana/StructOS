
package com.structos.structos;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import net.datastructures.AdjacencyMapGraph;
import net.datastructures.Edge;
import net.datastructures.Graph;
import net.datastructures.Vertex;
import java.io.IOException;

public class GrafosController {

    @FXML
    private TextField txtVertice;

    @FXML
    private TextField txtOrigen;

    @FXML
    private TextField txtDestino;

    @FXML
    private TextField txtPeso;

    @FXML
    private ComboBox<String> cmbOperacion;

    @FXML
    private TextField txtInicio;

    @FXML
    private Label lblEstado;

    @FXML
    private TextArea txtSalida;

    private Graph<String, Integer> grafo = new AdjacencyMapGraph<>(false);
    private final Map<String, Vertex<String>> vertices = new HashMap<>();

    @FXML
    public void initialize() {
        cmbOperacion.getItems().setAll(
                "Mostrar Grafo",
                "Recorrido BFS",
                "Recorrido DFS"
        );
        cmbOperacion.getSelectionModel().selectFirst();
    }

    @FXML
    private void onAgregarVertice() {
        String etiqueta = limpiarTexto(txtVertice.getText());
        if (etiqueta.isEmpty()) {
            lblEstado.setText("Escribe un nombre para el vértice.");
            return;
        }
        if (vertices.containsKey(etiqueta)) {
            lblEstado.setText("El vértice '" + etiqueta + "' ya existe.");
            return;
        }

        Vertex<String> v = grafo.insertVertex(etiqueta);
        vertices.put(etiqueta, v);
        txtVertice.clear();
        lblEstado.setText("Vértice '" + etiqueta + "' agregado. Total vértices: " + grafo.numVertices());
        actualizarResumenGrafo();
    }

    @FXML
    private void onAgregarArista() {
        String origen = limpiarTexto(txtOrigen.getText());
        String destino = limpiarTexto(txtDestino.getText());
        if (origen.isEmpty() || destino.isEmpty()) {
            lblEstado.setText("Indica vértice de origen y destino.");
            return;
        }

        int peso = 1;
        String textoPeso = limpiarTexto(txtPeso.getText());
        if (!textoPeso.isEmpty()) {
            try {
                peso = Integer.parseInt(textoPeso);
            } catch (NumberFormatException e) {
                lblEstado.setText("El peso debe ser un número entero.");
                return;
            }
        }

        Vertex<String> vOrigen = obtenerOCrearVertice(origen);
        Vertex<String> vDestino = obtenerOCrearVertice(destino);

        if (grafo.getEdge(vOrigen, vDestino) != null) {
            lblEstado.setText("Ya existe una arista entre '" + origen + "' y '" + destino + "'.");
            return;
        }

        grafo.insertEdge(vOrigen, vDestino, peso);
        txtOrigen.clear();
        txtDestino.clear();
        txtPeso.clear();
        lblEstado.setText("Arista " + origen + " — " + destino + " (peso " + peso + ") agregada.");
        actualizarResumenGrafo();
    }

    @FXML
    private void onEjecutar() {
        String op = cmbOperacion.getValue();
        if (op == null) {
            return;
        }

        switch (op) {
            case "Mostrar Grafo": {
                lblEstado.setText("Vértices: " + grafo.numVertices() + " | Aristas: " + grafo.numEdges());
                actualizarResumenGrafo();
                break;
            }
            case "Recorrido BFS": {
                String inicio = obtenerVerticeInicio();
                if (inicio == null) {
                    return;
                }
                List<String> orden = bfs(vertices.get(inicio));
                lblEstado.setText("BFS desde '" + inicio + "': " + String.join(" -> ", orden));
                txtSalida.setText("Recorrido en anchura (BFS) desde " + inicio + ":\n" + String.join(" -> ", orden));
                break;
            }
            case "Recorrido DFS": {
                String inicio = obtenerVerticeInicio();
                if (inicio == null) {
                    return;
                }
                List<String> orden = dfs(vertices.get(inicio));
                lblEstado.setText("DFS desde '" + inicio + "': " + String.join(" -> ", orden));
                txtSalida.setText("Recorrido en profundidad (DFS) desde " + inicio + ":\n" + String.join(" -> ", orden));
                break;
            }
            default:
                lblEstado.setText("Operación no reconocida.");
                break;
        }
    }

    @FXML
    private void onCargarEjemplo() {
        reiniciarGrafo();
        String[] nodos = {"A", "B", "C", "D", "E"};
        for (String n : nodos) {
            vertices.put(n, grafo.insertVertex(n));
        }
        grafo.insertEdge(vertices.get("A"), vertices.get("B"), 4);
        grafo.insertEdge(vertices.get("A"), vertices.get("C"), 2);
        grafo.insertEdge(vertices.get("B"), vertices.get("D"), 5);
        grafo.insertEdge(vertices.get("C"), vertices.get("D"), 8);
        grafo.insertEdge(vertices.get("C"), vertices.get("E"), 10);

        txtInicio.setText("A");
        lblEstado.setText("Ejemplo cargado (5 vértices, 5 aristas).");
        actualizarResumenGrafo();
    }

    @FXML
    private void onLimpiar() {
        reiniciarGrafo();
        txtVertice.clear();
        txtOrigen.clear();
        txtDestino.clear();
        txtPeso.clear();
        txtInicio.clear();
        txtSalida.clear();
        lblEstado.setText("Grafo reiniciado.");
    }

    private void reiniciarGrafo() {
        grafo = new AdjacencyMapGraph<>(false);
        vertices.clear();
    }

    private Vertex<String> obtenerOCrearVertice(String etiqueta) {
        Vertex<String> v = vertices.get(etiqueta);
        if (v == null) {
            v = grafo.insertVertex(etiqueta);
            vertices.put(etiqueta, v);
        }
        return v;
    }

    private String obtenerVerticeInicio() {
        if (vertices.isEmpty()) {
            lblEstado.setText("Primero agrega vértices o carga un ejemplo.");
            return null;
        }
        String inicio = limpiarTexto(txtInicio.getText());
        if (inicio.isEmpty()) {
            inicio = vertices.keySet().iterator().next();
            txtInicio.setText(inicio);
        }
        if (!vertices.containsKey(inicio)) {
            lblEstado.setText("El vértice inicial '" + inicio + "' no existe en el grafo.");
            return null;
        }
        return inicio;
    }

    private List<String> bfs(Vertex<String> inicio) {
        List<String> visitadosOrden = new LinkedList<>();
        Set<Vertex<String>> visitados = new HashSet<>();
        Queue<Vertex<String>> cola = new LinkedList<>();

        visitados.add(inicio);
        cola.add(inicio);

        while (!cola.isEmpty()) {
            Vertex<String> actual = cola.poll();
            visitadosOrden.add(actual.getElement());

            for (Edge<Integer> arista : grafo.outgoingEdges(actual)) {
                Vertex<String> vecino = grafo.opposite(actual, arista);
                if (!visitados.contains(vecino)) {
                    visitados.add(vecino);
                    cola.add(vecino);
                }
            }
        }
        return visitadosOrden;
    }

    private List<String> dfs(Vertex<String> inicio) {
        List<String> visitadosOrden = new LinkedList<>();
        Set<Vertex<String>> visitados = new HashSet<>();
        Stack<Vertex<String>> pila = new Stack<>();

        pila.push(inicio);

        while (!pila.isEmpty()) {
            Vertex<String> actual = pila.pop();
            if (!visitados.contains(actual)) {
                visitados.add(actual);
                visitadosOrden.add(actual.getElement());

                for (Edge<Integer> arista : grafo.outgoingEdges(actual)) {
                    Vertex<String> vecino = grafo.opposite(actual, arista);
                    if (!visitados.contains(vecino)) {
                        pila.push(vecino);
                    }
                }
            }
        }
        return visitadosOrden;
    }

    private void actualizarResumenGrafo() {
        StringBuilder sb = new StringBuilder();
        sb.append("Vértices (").append(grafo.numVertices()).append("): ");
        sb.append(String.join(", ", vertices.keySet())).append("\n\n");
        sb.append("Lista de adyacencia:\n");

        for (Vertex<String> v : grafo.vertices()) {
            sb.append("• ").append(v.getElement()).append(" -> ");
            List<String> vecinos = new LinkedList<>();
            for (Edge<Integer> e : grafo.outgoingEdges(v)) {
                Vertex<String> op = grafo.opposite(v, e);
                vecinos.add(op.getElement() + " (peso: " + e.getElement() + ")");
            }
            sb.append(vecinos.isEmpty() ? "sin conexiones" : String.join(", ", vecinos));
            sb.append("\n");
        }
        txtSalida.setText(sb.toString());
    }
    
    @FXML
private void onIrOrdenamiento() throws IOException {
    App.setRoot("ordenamiento");
}

    private String limpiarTexto(String s) {
        return s == null ? "" : s.trim();
    }
}


