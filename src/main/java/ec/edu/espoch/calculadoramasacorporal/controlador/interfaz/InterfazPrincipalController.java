
package ec.edu.espoch.calculadoramasacorporal.controlador.interfaz;

import ec.edu.espoch.calculadoramasacorporal.controlador.modelo.ControladorOperaciones;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;


public class InterfazPrincipalController {
   

    @FXML
    private TextField campoPeso;

    @FXML
    private TextField campoEstatura;

    @FXML
    private Label lblResultado;

    @FXML
    private Label lblClasificacion;

    @FXML
    private Label lblMensajeEstado;

    // Obtener el peso
    public String getPeso() {
        return campoPeso.getText();
    }

    // Obtener la estatura
    public String getEstatura() {
        return campoEstatura.getText();
    }

    // Mostrar el resultado
    public void mostrar(float respuesta, String clasificacion) {

        lblResultado.setText(
                String.format("IMC: %.2f kg/m²", respuesta));

        lblClasificacion.setText(clasificacion);

        lblMensajeEstado.setText("");
    }

    // Mostrar errores
    public void mostrarError(String mensaje) {

        lblResultado.setText("IMC:");
        lblClasificacion.setText("");
        lblMensajeEstado.setText(mensaje);
    }

    // Método para calcular
    @FXML
    private void handleCalcular() {

        lblMensajeEstado.setText("");

        if (campoPeso.getText().trim().isEmpty()
                || campoEstatura.getText().trim().isEmpty()) {

            mostrarError("Ingresa el peso y la estatura.");
            return;
        }

        ControladorOperaciones controlador = new ControladorOperaciones(this);

        controlador.controlarOperacion();
    }

    // Método para limpiar
    @FXML
    private void handleLimpiar() {

        campoPeso.clear();
        campoEstatura.clear();

        lblResultado.setText("IMC:");
        lblClasificacion.setText("");
        lblMensajeEstado.setText("");

        campoPeso.requestFocus();
    }
}
    

