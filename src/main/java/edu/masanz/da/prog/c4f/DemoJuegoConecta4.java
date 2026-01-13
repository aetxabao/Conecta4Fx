package edu.masanz.da.prog.c4f;

import java.util.Scanner;

import static edu.masanz.da.prog.c4f.Conf.*;

public class DemoJuegoConecta4 {

    public static void main(String[] args) {

        // número del jugador actual
        int turno = 1;

        Tablero tablero = new Tablero();
        Scanner sc = new Scanner(System.in);

//        mostrarIntro();

        char ganador = NADIE;

        while (ganador == NADIE) {
//            tablero.mostrar();
//            System.out.println("Turno del jugador " + turno );
//            System.out.printf("Elige columna [1-%d] : ", COLUMNAS);
//            int columna = Integer.parseInt(sc.nextLine().trim());
            int columna = 1 + (int)(Math.random() * COLUMNAS);
            char jugadorChar = String.valueOf(turno).charAt(0);
            if (!tablero.meterFicha(jugadorChar, columna - 1)) {
//                System.out.println("Movimiento inválido.");
                continue;
            }
            turno = (turno % JUGADORES) + 1;
            ganador = tablero.ganador();
        }

        tablero.mostrar();

        mostrarGanador(ganador);

    }

    private static void mostrarIntro() {
        imprimirCentrado("C O N E C T A   4");
        System.out.println();
        System.out.printf("Indique número de columna [1-%d] para\ncolocar la ficha del jugador actual.\n", COLUMNAS);
        System.out.println();
    }

    private static void mostrarGanador(char ganador) {
        String s = "";
        if (ganador == EMPATE) {
            s = "Ha habido un empate";
        } else if (ganador == NADIE) {
            s = "Nadie ha ganado"; // imposible, hay empate o ganador
        } else {
            s = String.format("El jugador %c ha ganado", ganador);
        }
        imprimirCentrado(s);
    }

    private static void imprimirCentrado(String txt) {
        int t = 40;
        System.out.println("*".repeat(t));
        int a1 = (t - 2 - txt.length()) / 2;
        int a2 = t - 2 - txt.length() - a1;
        System.out.println("*" + " ".repeat(a1) + txt + " ".repeat(a2) + "*");
        System.out.println("*".repeat(t));
    }

}
