package com.mycompany.determinantematriz;
import java.util.Scanner;
public class DeterminanteMatriz {
    //Determinante
    public static double determinante(double[][] matriz) {
        int n = matriz.length;
        //matriz 1x1
        if (n == 1) {
            return matriz[0][0];
        }
        //matriz 2x2
        if (n == 2) {
            return (matriz[0][0] * matriz[1][1]) - (matriz[0][1] * matriz[1][0]);
        }
        double det = 0;
        for (int j = 0; j < n; j++) {
            det += Math.pow(-1, j) * matriz[0][j] * determinante(subMatriz(matriz, 0, j));
        }
        return det;
    }
    //Submatriz
    private static double[][] subMatriz(double[][] matriz, int fila, int columna) {
        int n = matriz.length;
        double[][] sub = new double[n - 1][n - 1];
        int r = 0;
        for (int i = 0; i < n; i++) {
            if (i == fila) continue;
            int c = 0;
            for (int j = 0; j < n; j++) {
                if (j == columna) continue;
                sub[r][c] = matriz[i][j];
                c++;
            }
            r++;
        }
        return sub;
    }
    //Cofactores
    private static double[][] matrizCofactores(double[][] matriz) {
        int n = matriz.length;
        double[][] cofactores = new double[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                double minor = determinante(subMatriz(matriz, i, j));
                cofactores[i][j] = Math.pow(-1, i + j) * minor;
            }
        }
        return cofactores;
    }
    //Transpuesta
    private static double[][] transpuesta(double[][] matriz) {
        int n = matriz.length;
        double[][] transpuesta = new double[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                transpuesta[j][i] = matriz[i][j];
            }
        }
        return transpuesta;
    }
    //Inversa
    public static double[][] inversa(double[][] matriz) {
        int n = matriz.length;
        double det = determinante(matriz);
        if (det == 0) {
            System.out.println("La matriz no tiene inversa");
            return null;
        }
        double[][] cofactores = matrizCofactores(matriz);
        double[][] adjunta = transpuesta(cofactores);
        double[][] inversa = new double[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                inversa[i][j] = adjunta[i][j] / det;
            }
        }
        return inversa;
    }
    //mostrar
    private static void mostrarMatriz(double[][] matriz) {
        if (matriz == null) return;
        for (double[] fila : matriz) {
            for (double val : fila) {
                System.out.printf("%10.4f ", val);
            }
            System.out.println();
        }
    }
    //main
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Tamanio de la matriz: ");
        int n = sc.nextInt();
        double[][] matriz = new double[n][n];
        System.out.println("Ingrese los datos de la matriz:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matriz[i][j] = sc.nextDouble();
            }
        }
        //Determinante
        double det = determinante(matriz);
        System.out.println("\nDeterminante = " + det);
        //Inversa
        System.out.println("\nMatriz inversa:");
        double[][] inv = inversa(matriz);
        mostrarMatriz(inv);
    }
}