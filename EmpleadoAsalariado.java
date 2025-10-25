package model;

public class EmpleadoAsalariado extends Empleado {
    private double salarioMensual;
    private String tipoContrato;
    public static final double BONO_ALIMENTACION = 1000000.0;

    public EmpleadoAsalariado(String id, String nombre, int aniosEmpresa, double salarioMensual, String tipoContrato) {
        super(id, nombre, aniosEmpresa);
        this.salarioMensual = salarioMensual;
        this.tipoContrato = tipoContrato;
    }

    @Override
    public double calcularSalarioBruto() {
        double bono = 0;
        if (aniosEmpresa > 5) {
            bono = salarioMensual * 0.10;
        }
        return salarioMensual + bono;
    }

    public double getBonoAlimentacion() {
        return BONO_ALIMENTACION;
    }

    @Override
    public String toString() {
        return getDetalles() + " | Asalariado | Salario mensual: $" + salarioMensual;
    }
}
