
package com.mycompany.ordenacionmatriz;

import java.util.Arrays;
public class OrdenacionMatriz {


public static void main(String[] args) {
        int[][] matriz = {
            {9, 2, 7},
            {4, 8, 3},
            {6, 1, 5}
        };

        System.out.println("Matriz Original:");
        imprimirMatriz(matriz);

        System.out.println("\nOrdenando las filas de la matriz...");
        for (int i = 0; i < matriz.length; i++) {
            Arrays.sort(matriz[i]);
        }

        System.out.println("\nMatriz Ordenada:");
        imprimirMatriz(matriz);
    }

    public static void imprimirMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}    