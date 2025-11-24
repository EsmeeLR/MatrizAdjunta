import java.io.*;
import java.util.Scanner;

public class MatrizAdjunta {

    // Método para calcular la matriz adjunta
    public static double[][] adjunta(double[][] matriz) {
        int n = matriz.length;
        double[][] cofactores = new double[n][n];

        // Calcular cofactores
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                cofactores[i][j] = cofactor(matriz, i, j);
            }
        }

        // Transponer la matriz de cofactores
        double[][] adjunta = new double[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                adjunta[i][j] = cofactores[j][i];
            }
        }

        return adjunta;
    }

    // Calcular cofactor de un elemento
    private static double cofactor(double[][] matriz, int fila, int columna) {
        int n = matriz.length;
        double[][] menor = new double[n - 1][n - 1];

        int r = 0;
        for (int i = 0; i < n; i++) {
            if (i == fila) continue;
            int c = 0;
            for (int j = 0; j < n; j++) {
                if (j == columna) continue;
                menor[r][c] = matriz[i][j];
                c++;
            }
            r++;
        }

        return Math.pow(-1, fila + columna) * determinante(menor);
    }

    // Determinante recursivo
    private static double determinante(double[][] matriz) {
        int n = matriz.length;
        if (n == 1) return matriz[0][0];
        if (n == 2) return matriz[0][0] * matriz[1][1] - matriz[0][1] * matriz[1][0];

        double det = 0;
        for (int j = 0; j < n; j++) {
            det += Math.pow(-1, j) * matriz[0][j] * cofactor(matriz, 0, j);
        }
        return det;
    }

    // Método para imprimir la matriz
    public static void imprimirMatriz(double[][] matriz) {
        for (double[] fila : matriz) {
            for (double valor : fila) {
                System.out.print((int) valor + " ");
            }
            System.out.println();
        }
    }

    // Guardar matriz en archivo como enteros
    public static void guardarEnArchivo(double[][] matriz, String nombreArchivo) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(nombreArchivo));
        for (double[] fila : matriz) {
            for (double valor : fila) {
                bw.write((int) valor + " ");
            }
            bw.newLine();
        }
        bw.close();
    }

    // Programa principal para probar
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el tamaño de la matriz cuadrada (n x n):");
        int n = sc.nextInt();
        double[][] matriz = new double[n][n];

        System.out.println("Ingrese los elementos de la matriz:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matriz[i][j] = sc.nextDouble();
            }
        }

        System.out.println("Matriz original:");
        imprimirMatriz(matriz);

        double[][] adjunta = adjunta(matriz);

        System.out.println("Matriz adjunta:");
        imprimirMatriz(adjunta);

        // Guardar en archivo
        guardarEnArchivo(adjunta, "salida.txt");
        System.out.println("La matriz adjunta se guardó en salida.txt");

        sc.close(); // cerrar Scanner
    }
}