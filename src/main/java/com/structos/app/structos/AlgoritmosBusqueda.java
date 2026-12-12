package com.structos.app.structos;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AlgoritmosBusqueda {

    public static class ResultadoBusqueda {
        private final int indice;
        private final int comparaciones;
        private final List<String> pasos;

        public ResultadoBusqueda(int indice, int comparaciones, List<String> pasos) {
            this.indice = indice;
            this.comparaciones = comparaciones;
            this.pasos = pasos;
        }

        public int getIndice() {
            return indice;
        }

        public int getComparaciones() {
            return comparaciones;
        }

        public List<String> getPasos() {
            return pasos;
        }

        public boolean encontrado() {
            return indice != -1;
        }
    }

    public static ResultadoBusqueda busquedaLineal(int[] arreglo, int objetivo) {
        List<String> pasos = new ArrayList<>();
        int comparaciones = 0;

        if (arreglo == null || arreglo.length == 0) {
            pasos.add("El arreglo está vacío.");
            return new ResultadoBusqueda(-1, comparaciones, pasos);
        }

        for (int i = 0; i < arreglo.length; i++) {
            comparaciones++;
            pasos.add("Paso " + comparaciones + ": comparando objetivo (" + objetivo + ") con índice " + i + " [" + arreglo[i] + "].");
            if (arreglo[i] == objetivo) {
                pasos.add("Encontrado en el índice " + i + ".");
                return new ResultadoBusqueda(i, comparaciones, pasos);
            }
        }

        pasos.add("El elemento no se encontró en el arreglo.");
        return new ResultadoBusqueda(-1, comparaciones, pasos);
    }

    /**
     * Búsqueda binaria: requiere que el arreglo esté ordenado de menor a mayor.
     * Complejidad temporal: O(log n).
     */
    public static ResultadoBusqueda busquedaBinaria(int[] arregloOrdenado, int objetivo) {
        List<String> pasos = new ArrayList<>();
        int comparaciones = 0;

        if (arregloOrdenado == null || arregloOrdenado.length == 0) {
            pasos.add("El arreglo está vacío.");
            return new ResultadoBusqueda(-1, comparaciones, pasos);
        }

        int izquierda = 0;
        int derecha = arregloOrdenado.length - 1;

        while (izquierda <= derecha) {
            int medio = izquierda + (derecha - izquierda) / 2;
            comparaciones++;
            pasos.add(
                "Paso " + comparaciones + ": rango [" + izquierda + ".." + derecha +
                "], medio=" + medio + " (" + arregloOrdenado[medio] + ") vs objetivo (" + objetivo + ")."
            );

            if (arregloOrdenado[medio] == objetivo) {
                pasos.add("Encontrado en el índice " + medio + ".");
                return new ResultadoBusqueda(medio, comparaciones, pasos);
            } else if (arregloOrdenado[medio] < objetivo) {
                izquierda = medio + 1;
            } else {
                derecha = medio - 1;
            }
        }

        pasos.add("El elemento no se encontró en el arreglo.");
        return new ResultadoBusqueda(-1, comparaciones, pasos);
    }

    /**
     * Utilidad para ordenar una copia del arreglo antes de aplicar búsqueda binaria.
     */
    public static int[] ordenarCopia(int[] arreglo) {
        if (arreglo == null) {
            return new int[0];
        }
        int[] copia = Arrays.copyOf(arreglo, arreglo.length);
        Arrays.sort(copia);
        return copia;
    }
}