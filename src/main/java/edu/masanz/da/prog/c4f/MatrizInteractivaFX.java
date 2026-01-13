package edu.masanz.da.prog.c4f;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import static edu.masanz.da.prog.c4f.Conf.*;

public class MatrizInteractivaFX extends Application {

    private GridPane gridPane;

    private Label infoLabel;

    private Tablero tablero;

    private int turno = 1;
    private char ganador = NADIE;


    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        gridPane = new GridPane();
        gridPane.setAlignment(Pos.CENTER);
        gridPane.setStyle("-fx-background-color: white;");

        infoLabel = new Label("¡Has ganado!");
        infoLabel.setFont(Font.font("Arial", FontWeight.BOLD, 40));
        infoLabel.setVisible(false);

        StackPane stackPane = new StackPane(gridPane, infoLabel);
        String css = String.format("-fx-background-color: black; -fx-padding: %d;", PADDING);
        stackPane.setStyle(css);

        tablero = new Tablero();
        char[][] matriz = tablero.getMatriz();
        pintarMatriz(matriz);

        int width = COLUMNAS * TAMANO_CELDA + PADDING * 2;
        int height = FILAS * TAMANO_CELDA + PADDING * 2;
        Scene scene = new Scene(stackPane, width, height);
        scene.setOnKeyPressed(event -> {
            if(event.getCode() == KeyCode.ESCAPE) {
                tablero.inicializar();
                turno = 1;
                ganador = NADIE;
                infoLabel.setVisible(false);
                pintarMatriz(matriz);
            }
        });
        stage.setResizable(false);
        stage.setTitle(TITLE);
        stage.setScene(scene);
        stage.show();
    }

    public void pintarMatriz(char[][] matriz) {
        gridPane.getChildren().clear();

        int filas = matriz.length;
        int cols = matriz[0].length;

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < cols; j++) {
                char valor = matriz[i][j];

                Rectangle fondo = new Rectangle(TAMANO_CELDA, TAMANO_CELDA);
                fondo.setFill(obtenerColorPorNumero(valor));

                Label texto = new Label(String.valueOf(valor));
                texto.setTextFill(Color.WHITE);
                texto.setFont(Font.font("Arial", FontWeight.BOLD, 20));

                StackPane celda = new StackPane(fondo, texto);

                final int filaActual = i;
                final int colActual = j;

                celda.setOnMouseEntered(event -> {
                    fondo.setOpacity(0.7);
                });

                celda.setOnMouseExited(event -> {
                    fondo.setOpacity(1);
                });

                celda.setOnMouseClicked(event -> {
                    System.out.println("Has hecho clic en -> Fila: " + filaActual + ", Columna: " + colActual + " | Valor: " + valor);

                    if (ganador == NADIE) {

                        if (tablero.meterFicha(String.valueOf(turno).charAt(0), colActual)) {
                            turno = (turno % JUGADORES) + 1;
                        } else {
                            System.out.println("Movimiento inválido.");
                            return;
                        }

                        pintarMatriz(matriz);

                        ganador = tablero.ganador();
                        if ( ganador == EMPATE) {
                            System.out.println("Empate");
                            infoLabel.setVisible(true);
                        } else if ( ganador != NADIE) {
                            System.out.println("Ganaste");
                            infoLabel.setVisible(true);
                        } else {
                            infoLabel.setVisible(false);
                        }

                    }

                });

                gridPane.add(celda, j, i);
            }
        }
    }

    private Color obtenerColorPorNumero(char letra) {
        if (letra == VACIO) {
            return COLORES[0];
        }
        int x = Integer.parseInt(String.valueOf(letra));
        if (x >= 0 && x < COLORES.length) {
            return COLORES[x];
        }
        return BLANCO;
    }

}
