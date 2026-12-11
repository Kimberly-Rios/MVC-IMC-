module ec.edu.espoch.calculadoramasacorporal {

    requires javafx.controls;
    requires javafx.fxml;

    opens ec.edu.espoch.calculadoramasacorporal to javafx.fxml;

    opens ec.edu.espoch.calculadoramasacorporal.controlador.interfaz
            to javafx.fxml;

    exports ec.edu.espoch.calculadoramasacorporal;

    exports ec.edu.espoch.calculadoramasacorporal.controlador.interfaz;
}