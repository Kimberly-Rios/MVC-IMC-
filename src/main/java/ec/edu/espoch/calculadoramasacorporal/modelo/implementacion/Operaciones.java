
package ec.edu.espoch.calculadoramasacorporal.modelo.implementacion;

import ec.edu.espoch.calculadoramasacorporal.modelo.interfaz.InterfazOperacion;
import ec.edu.espoch.calculadoramasacorporal.modelo.objeto.Operacion;


public class Operaciones implements InterfazOperacion {
    
    @Override
    public float calcularIMC(Operacion operacion) {

        return operacion.getPeso()
                / (operacion.getEstatura() * operacion.getEstatura());
    }

    @Override
    public String clasificarIMC(float imc) {

        if (imc < 18.5) {
            return "Bajo peso";

        } else if (imc < 25) {
            return "Peso normal";

        } else if (imc < 30) {
            return "Sobrepeso";

        } else {
            return "Obesidad";
        }
    }
}
    

