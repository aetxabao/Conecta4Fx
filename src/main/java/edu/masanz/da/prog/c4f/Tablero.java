package edu.masanz.da.prog.c4f;

import static edu.masanz.da.prog.c4f.Conf.*;

public class Tablero {

    private char[][] matriz;


    public Tablero() {
        // TODO Tablero
    }

    public char[][] getMatriz() {
        return matriz;
    }

    public void inicializar() {
        // TODO inicializar
    }

    public void mostrar() {
        // TODO mostrar
    }

    public boolean meterFicha(char valor, int columna) {
        // TODO meterFicha
        return false;
    }

    public char ganador() {
        // TODO ganador
        return NADIE;
    }

    private boolean conecta4(char c, int i, int j) {
        if (c == VACIO) return false;
        // TODO conecta4

        // Horizontal


        // Vertical


        // Diagonal derecha


        // Diagonal izquierda


        return false;
    }


}
