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

}