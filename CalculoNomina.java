package util;

import java.util.List;
import model.Empleado;

public class CalculoNomina {
    public static final double PORC_SEG_PENSION = 0.04; // 4%
    public static final double PORC_ARL = 0.005; // 0.5%

    public static double calcularDeducciones(double salarioBruto) {
        return salarioBruto * (PORC_SEG_PENSION + PORC_ARL);
    }

    public static double calcularFondoAhorro(double salarioBruto) {
        return salarioBruto * 0.02; // 2%
    }

    public static double calcularNominaTotal(List<Empleado> empleados) {
        double total = 0;
        for (Empleado e : empleados) {
            total += e.calcularSalarioBruto();
        }
        return total;
    }
}
