package model;

public abstract class Empleado {
    protected String id;
    protected String nombre;
    protected int aniosEmpresa;

    public Empleado(String id, String nombre, int aniosEmpresa) {
        this.id = id;
        this.nombre = nombre;
        this.aniosEmpresa = aniosEmpresa;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public int getAniosEmpresa() { return aniosEmpresa; }

    public abstract double calcularSalarioBruto();

    public double calcularSalarioNeto() {
        double bruto = calcularSalarioBruto();
        double ded = util.CalculoNomina.calcularDeducciones(bruto);
        double neto = bruto - ded;
        if (neto < 0) neto = 0;
        return neto;
    }

    public String getDetalles() {
        return String.format("%s - %s (años: %d)", id, nombre, aniosEmpresa);
    }
}
