package edu.masanz.da.prog.c4f;

import javafx.scene.paint.Color;

public final class Conf {

    public static final int FILAS = 6;
    public static final int COLUMNAS = 7;
    public static final int JUGADORES = 2;
    public static final char VACIO = '_';
    public static final char EMPATE = 'E';
    public static final char NADIE = 'N';



    public static final String TITLE = "CONECTA 4";
    public static final Color[] COLORES = {
            Color.YELLOW,
            Color.BLUE,
            Color.RED,
            Color.GREEN,
            Color.PINK,
    };
    public static final Color BLANCO = Color.rgb(255, 255, 255);
    public static final int TAMANO_CELDA = 50;
    public static final int PADDING = 20;

    private Conf() { }

}
