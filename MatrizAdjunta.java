import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class MatrizAdjunta {

    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(new File("entrada.txt"));

            int n = sc.nextInt();
            int[][] matriz = new int[n][n];

            // Leer matriz
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    matriz[i][j] = sc.nextInt();
                }
            }
            sc.close();
                        // Calcular adjunta
            int[][] adj = new int[n][n];

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    int signo = ((i + j) % 2 == 0) ? 1 : -1;
                    adj[j][i] = signo * getDeterminante(matriz, i, j, n);
                }
            }

