
package ec.edu.espoch.calculadoramasacorporal.controlador.modelo;

import ec.edu.espoch.calculadoramasacorporal.controlador.interfaz.InterfazPrincipalController;
import ec.edu.espoch.calculadoramasacorporal.modelo.implementacion.Operaciones;
import ec.edu.espoch.calculadoramasacorporal.modelo.interfaz.InterfazOperacion;
import ec.edu.espoch.calculadoramasacorporal.modelo.objeto.Operacion;


public class ControladorOperaciones {

    private InterfazPrincipalController controladorInterfaz;

    public ControladorOperaciones(InterfazPrincipalController controladorInterfaz) {
        this.controladorInterfaz = controladorInterfaz;
    }

    public void controlarOperacion() {

        try {

            float peso = Float.parseFloat(
                    controladorInterfaz.getPeso().trim().replace(",", "."));

            float estatura = Float.parseFloat(
                    controladorInterfaz.getEstatura().trim().replace(",", "."));

            if (!Float.isFinite(peso) || !Float.isFinite(estatura)
                    || peso <= 0 || estatura <= 0) {

                controladorInterfaz.mostrarError(
                        "El peso y la estatura deben ser valores positivos.");

                return;
            }

            Operacion operacion = new Operacion(peso, estatura);

            InterfazOperacion interfazOperacion = new Operaciones();

            float respuesta = interfazOperacion.calcularIMC(operacion);

            if (!Float.isFinite(respuesta) || respuesta <= 0) {

                controladorInterfaz.mostrarError(
                        "Error: Los valores ingresados no son validos.");

                return;
            }

            String clasificacion =
                    interfazOperacion.clasificarIMC(respuesta);

            controladorInterfaz.mostrar(respuesta, clasificacion);

        } catch (NumberFormatException e) {

            controladorInterfaz.mostrarError(
                    "Error: Ingresa unicamente numeros.");
        }
    }
}
    

