
package ec.edu.espoch.calculadoramasacorporal.modelo.interfaz;

import ec.edu.espoch.calculadoramasacorporal.modelo.objeto.Operacion;


public interface InterfazOperacion {

    public float calcularIMC(Operacion operacion);
    public String clasificarIMC(float imc);
}
    

