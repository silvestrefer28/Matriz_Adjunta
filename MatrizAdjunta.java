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

            
            // CALCULAR MATRIZ ADJUNTA
            
            int[][] adj = new int[n][n];

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    int signo = ((i + j) % 2 == 0) ? 1 : -1;
                    adj[j][i] = signo * getDeterminante(matriz, i, j, n);
                }
            }

            
            // GUARDAR ARCHIVO DE SALIDA
            
            FileWriter salida = new FileWriter("salida.txt");
            salida.write("Adjunta:\n");

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    salida.write(adj[i][j] + " ");
                }
                salida.write("\n");
            }

            salida.close();
            System.out.println("Archivo salida.txt creado");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    
    // Calcular determinante quitando fila p y columna q
    
    public static int getDeterminante(int[][] A, int p, int q, int n) {
        int[][] temp = new int[n - 1][n - 1];
        int fila = 0, col = 0;

        for (int i = 0; i < n; i++) {
            if (i == p) continue;
            col = 0;
            for (int j = 0; j < n; j++) {
                if (j == q) continue;

                temp[fila][col] = A[i][j];
                col++;
            }
            fila++;
        }

        return determinante(temp, n - 1);
    }

    
    // Determinante simple
    
    public static int determinante(int[][] A, int n) {
        if (n == 1)
            return A[0][0];

        int det = 0;
        int signo = 1;

        for (int i = 0; i < n; i++) {
            det += signo * A[0][i] * determinante(quitar(A, 0, i, n), n - 1);
            signo = -signo;
        }

        return det;
    }

    
    // Quitar fila y columna
    
    public static int[][] quitar(int[][] A, int p, int q, int n) {
        int[][] temp = new int[n - 1][n - 1];
        int fila = 0, col = 0;

        for (int i = 0; i < n; i++) {
            if (i == p) continue;
            col = 0;
            for (int j = 0; j < n; j++) {
                if (j == q) continue;

                temp[fila][col] = A[i][j];
                col++;
            }
            fila++;
        }
        return temp;
    }
}
