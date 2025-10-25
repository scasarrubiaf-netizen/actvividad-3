package model;

public class EmpleadoPorComision extends Empleado {
    private double salarioBase;
    private double ventas;
    private double porcentajeComision; // decimal (ej. 0.05 = 5%)
    public static final double BONO_ALIMENTACION = 1000000.0;

    public EmpleadoPorComision(String id, String nombre, int aniosEmpresa, double salarioBase, double ventas, double porcentajeComision) {
        super(id, nombre, aniosEmpresa);
        if (ventas < 0) throw new IllegalArgumentException("Ventas no pueden ser negativas.");
        this.salarioBase = salarioBase;
        this.ventas = ventas;
        this.porcentajeComision = porcentajeComision;
    }

    @Override
    public double calcularSalarioBruto() {
        double comision = ventas * porcentajeComision;
        double bonoVentas = 0;
        if (ventas > 20000000.0) {
            bonoVentas = ventas * 0.03; // 3% adicional sobre ventas
        }
        return salarioBase + comision + bonoVentas;
    }

    public double getBonoAlimentacion() {
        return BONO_ALIMENTACION;
    }

    @Override
    public String toString() {
        return getDetalles() + " | Por Comisión | Base: $" + salarioBase + " | Ventas: $" + ventas;
    }
}
