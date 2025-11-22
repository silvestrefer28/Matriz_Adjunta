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
