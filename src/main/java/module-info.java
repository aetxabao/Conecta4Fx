module edu.masanz.da.prog.conecta4fx {
    requires javafx.controls;
    requires javafx.fxml;

    opens edu.masanz.da.prog.c4f to javafx.fxml;
    exports edu.masanz.da.prog.c4f;
}