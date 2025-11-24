import java.io.*;
import java.util.Scanner;

public class MatrizAdjuntaTesting {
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
        MatrizAdjunta.imprimirMatriz(matriz);

        double[][] adjunta = MatrizAdjunta.adjunta(matriz);

        System.out.println("Matriz adjunta:");
        MatrizAdjunta.imprimirMatriz(adjunta);

        // Guardar en archivo
        MatrizAdjunta.guardarEnArchivo(adjunta, "salida.txt");
        System.out.println("La matriz adjunta se guardó en salida.txt");

        sc.close(); // cerrar Scanner
    }
}