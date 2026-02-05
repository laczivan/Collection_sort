/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.provadv2026.unidad1.collection_sort;

import java.util.*;

/**
 *
 * @author zunig
 */
public class Collection_Sort {
    public static void main(String[] args) {
        int tamaño = 50000; 
        
        List<Integer> ordenada = new ArrayList<>();
        List<Integer> inversa = new ArrayList<>();
        List<Integer> aleatoria = new ArrayList<>();

        for (int i = 0; i < tamaño; i++) {
            ordenada.add(i);
            inversa.add(tamaño - i);
            aleatoria.add((int) (Math.random() * tamaño));
        }

        // Prueba 1 con litsa ya ordenada
        probar("ORDENADA", ordenada);

        // Prueba 2 con lista a la inversa
        probar("INVERSA", inversa);

        // Prueba 3 con numeros aleatorios
        probar("ALEATORIA", aleatoria);

        // Prueba 4 lista pequeña
        List<Integer> pequeña = new ArrayList<>(Arrays.asList(5, 1, 9, 3, 2));
        probar("PEQUEÑA", pequeña);
    }

    public static void probar(String tipo, List<Integer> lista) {
        long inicio = System.nanoTime(); //para contar el tiempo
        
        Collections.sort(lista);
        
        long fin = System.nanoTime(); //terminamos de contar el tiempo
        double duracion = (fin - inicio) / 1_000_000.0; // segundos

        
        System.out.println("Escenario " + tipo + ": tardó " + duracion+ " segundos" );
    }
}

