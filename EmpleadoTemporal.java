package model;

public class EmpleadoTemporal extends Empleado {
    private double salarioMensual;
    private String fechaFinContrato;

    public EmpleadoTemporal(String id, String nombre, int aniosEmpresa, double salarioMensual, String fechaFinContrato) {
        super(id, nombre, aniosEmpresa);
        this.salarioMensual = salarioMensual;
        this.fechaFinContrato = fechaFinContrato;
    }

    @Override
    public double calcularSalarioBruto() {
        return salarioMensual;
    }

    @Override
    public String toString() {
        return getDetalles() + " | Temporal | Salario: $" + salarioMensual + " | Fin: " + fechaFinContrato;
    }
}
