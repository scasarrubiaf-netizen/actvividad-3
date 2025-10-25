package model;

public class EmpleadoPorHoras extends Empleado {
    private double horasTrabajadas;
    private double tarifaHora;
    private boolean aceptaFondoAhorro;

    public EmpleadoPorHoras(String id, String nombre, int aniosEmpresa, double horasTrabajadas, double tarifaHora, boolean aceptaFondoAhorro) {
        super(id, nombre, aniosEmpresa);
        if (horasTrabajadas < 0) throw new IllegalArgumentException("Horas trabajadas no pueden ser negativas.");
        this.horasTrabajadas = horasTrabajadas;
        this.tarifaHora = tarifaHora;
        this.aceptaFondoAhorro = aceptaFondoAhorro;
    }

    @Override
    public double calcularSalarioBruto() {
        double normales = Math.min(horasTrabajadas, 40) * tarifaHora;
        double extras = Math.max(0, horasTrabajadas - 40) * tarifaHora * 1.5;
        return normales + extras;
    }

    @Override
    public double calcularSalarioNeto() {
        double bruto = calcularSalarioBruto();
        double ded = util.CalculoNomina.calcularDeducciones(bruto);
        if (aniosEmpresa > 1 && aceptaFondoAhorro) {
            ded += util.CalculoNomina.calcularFondoAhorro(bruto);
        }
        double neto = bruto - ded;
        if (neto < 0) neto = 0;
        return neto;
    }

    public boolean isAceptaFondoAhorro() {
        return aceptaFondoAhorro;
    }

    @Override
    public String toString() {
        return getDetalles() + " | Por Horas | Horas: " + horasTrabajadas + " | Tarifa: $" + tarifaHora;
    }
}
