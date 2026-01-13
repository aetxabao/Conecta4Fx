package edu.masanz.da.prog.c4f;

import static edu.masanz.da.prog.c4f.Conf.*;

public class Tablero {

    private char[][] matriz;


    public Tablero() {
        matriz = new char[FILAS][COLUMNAS];
        inicializar();
    }

    public char[][] getMatriz() {
        return matriz;
    }

    public void inicializar() {
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                matriz[i][j] = VACIO;
            }
        }
    }

    public void mostrar() {
        System.out.println("TABLERO:");
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public boolean meterFicha(char valor, int columna) {
        if (columna < 0 || columna >= COLUMNAS) return false;
        if (matriz[0][columna] != VACIO) return false;
        for (int fila = FILAS - 1; fila >= 0; fila--) {
            if (matriz[fila][columna] == VACIO) {
                matriz[fila][columna] = valor;
                return true;
            }
        }
        return false;
    }

    public char ganador() {
        for (int i = FILAS - 1; i >= 0; i--) {
            for (int j = 0; j < COLUMNAS; j++) {
                char c = matriz[i][j];
                if (conecta4(c, i, j)) {
                    return c;
                }
            }
        }
        if (matriz[0][0] != VACIO) {
            boolean lleno = true;
            for (int j = 0; j < COLUMNAS; j++) {
                if (matriz[0][j] == VACIO) {
                    lleno = false;
                    break;
                }
            }
            if (lleno) {
                return 'E'; // Empate
            }
        }
        return NADIE;
    }

    private boolean conecta4(char c, int i, int j) {
        if (c == VACIO) return false;

        // Horizontal
        if (j + 3 < COLUMNAS &&
            matriz[i][j + 1] == c &&
            matriz[i][j + 2] == c &&
            matriz[i][j + 3] == c) {
            return true;
        }

        // Vertical
        if (i + 3 < FILAS &&
            matriz[i + 1][j] == c &&
            matriz[i + 2][j] == c &&
            matriz[i + 3][j] == c) {
            return true;
        }

        // Diagonal derecha
        if (i + 3 < FILAS && j + 3 < COLUMNAS &&
            matriz[i + 1][j + 1] == c &&
            matriz[i + 2][j + 2] == c &&
            matriz[i + 3][j + 3] == c) {
            return true;
        }

        // Diagonal izquierda
        if (i + 3 < FILAS && j - 3 >= 0 &&
            matriz[i + 1][j - 1] == c &&
            matriz[i + 2][j - 2] == c &&
            matriz[i + 3][j - 3] == c) {
            return true;
        }

        return false;
    }


}
