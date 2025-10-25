package app;

import model.*;
import util.CalculoNomina;
import javax.swing.*;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class App {
    private static final DecimalFormat DF = new DecimalFormat("#,##0.00");
    private static final List<Empleado> empleados = new ArrayList<>();

    // Valores fijos por tipo (se usan cuando el usuario agrega un empleado)
    private static final double SALARIO_FIJO_ASALAR = 2500000.0;
    private static final double TARIFA_HORA_FIJA = 15000.0;
    private static final double SALARIO_BASE_COMISION = 900000.0;
    private static final double PORC_COMISION_FIJO = 0.05; // 5%
    private static final double SALARIO_TEMPORAL_FIJO = 1800000.0;

    public static void main(String[] args) {
        // Precargamos dos empleados (uno asalariado y uno por comisión)
        empleados.add(new EmpleadoAsalariado("E001", "Carlos Pérez", 6, 3000000.0, "Indefinido"));
        empleados.add(new EmpleadoPorComision("E002", "Sofía López", 4, 1200000.0, 25000000.0, 0.05));

        String[] opciones = {"Mostrar empleados", "Agregar empleado (valores fijos)", "Calcular nómina total", "Salir"};

        while (true) {
            String opcion = (String) JOptionPane.showInputDialog(
                    null,
                    "Seleccione una opción",
                    "Sistema de Nómina",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            if (opcion == null || opcion.equals("Salir")) {
                break;
            }

            switch (opcion) {
                case "Mostrar empleados":
                    mostrarEmpleados();
                    break;
                case "Agregar empleado (valores fijos)":
                    agregarEmpleadoFijo();
                    break;
                case "Calcular nómina total":
                    double total = CalculoNomina.calcularNominaTotal(empleados);
                    JOptionPane.showMessageDialog(null, "Nómina total a pagar: $" + DF.format(total),
                            "Nómina total", JOptionPane.INFORMATION_MESSAGE);
                    break;
            }
        }

        JOptionPane.showMessageDialog(null, "Programa finalizado.", "Salida", JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);
    }

    private static void mostrarEmpleados() {
        StringBuilder sb = new StringBuilder();
        for (Empleado e : empleados) {
            double bruto = e.calcularSalarioBruto();
            double deducciones = util.CalculoNomina.calcularDeducciones(bruto);
            double neto = (e instanceof EmpleadoPorHoras) ? ((EmpleadoPorHoras) e).calcularSalarioNeto() : e.calcularSalarioNeto();

            sb.append(e.getDetalles()).append("\n");
            sb.append("  Salario bruto: $").append(DF.format(bruto)).append("\n");
            sb.append("  Deducciones: $").append(DF.format(deducciones)).append("\n");

            if (e instanceof EmpleadoAsalariado) {
                sb.append("  Bono alimentación (empresa): $").append(DF.format(((EmpleadoAsalariado) e).getBonoAlimentacion())).append("\n");
            } else if (e instanceof EmpleadoPorComision) {
                sb.append("  Bono alimentación (empresa): $").append(DF.format(((EmpleadoPorComision) e).getBonoAlimentacion())).append("\n");
            } else if (e instanceof EmpleadoPorHoras) {
                EmpleadoPorHoras eh = (EmpleadoPorHoras) e;
                if (eh.getAniosEmpresa() > 1 && eh.isAceptaFondoAhorro()) {
                    double fondo = util.CalculoNomina.calcularFondoAhorro(bruto);
                    sb.append("  Fondo de ahorro (2%): $").append(DF.format(fondo)).append("\n");
                }
            }

            sb.append("  Salario neto: $").append(DF.format(neto)).append("\n");
            sb.append("----------------------------------------\n");
        }

        JTextArea area = new JTextArea(sb.toString());
        area.setEditable(false);
        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new java.awt.Dimension(600, 400));
        JOptionPane.showMessageDialog(null, scroll, "Empleados", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void agregarEmpleadoFijo() {
        String[] tipos = {"Asalariado", "Por Horas", "Por Comisión", "Temporal"};
        String tipo = (String) JOptionPane.showInputDialog(null, "Seleccione el tipo de empleado",
                "Agregar empleado", JOptionPane.PLAIN_MESSAGE, null, tipos, tipos[0]);
        if (tipo == null) return;

        String id = "E" + String.format("%03d", empleados.size() + 1);
        String nombre = JOptionPane.showInputDialog("Nombre completo (se puede dejar vacío para usar valor por defecto):");
        if (nombre == null) return;
        if (nombre.trim().isEmpty()) {
            nombre = "Empleado " + id;
        }
        int anios = 0;
        try {
            String aniosStr = JOptionPane.showInputDialog("Años en la empresa (entero, por defecto 0):");
            if (aniosStr == null) return;
            anios = Integer.parseInt(aniosStr);
            if (anios < 0) { JOptionPane.showMessageDialog(null, "Años no pueden ser negativos.", "Error", JOptionPane.ERROR_MESSAGE); return; }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Entrada numérica inválida. Se usará 0 años.", "Aviso", JOptionPane.WARNING_MESSAGE);
            anios = 0;
        }

        Empleado nuevo = null;
        switch (tipo) {
            case "Asalariado" -> {
                double salario = SALARIO_FIJO_ASALAR;
                nuevo = new EmpleadoAsalariado(id, nombre, anios, salario, "Indefinido");
            }
            case "Por Horas" -> {
                double horas = 40.0; // valor fijo
                double tarifa = TARIFA_HORA_FIJA;
                boolean acepta = true; // fijo
                nuevo = new EmpleadoPorHoras(id, nombre, anios, horas, tarifa, acepta);
            }
            case "Por Comisión" -> {
                double base = SALARIO_BASE_COMISION;
                double ventas = 5000000.0; // fijo
                double porc = PORC_COMISION_FIJO;
                nuevo = new EmpleadoPorComision(id, nombre, anios, base, ventas, porc);
            }
            case "Temporal" -> {
                double salario = SALARIO_TEMPORAL_FIJO;
                String fechaFin = "2025-12-31";
                nuevo = new EmpleadoTemporal(id, nombre, anios, salario, fechaFin);
            }
        }

        if (nuevo != null) {
            empleados.add(nuevo);
            JOptionPane.showMessageDialog(null, "Empleado agregado: " + nuevo.getDetalles(), "OK", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
