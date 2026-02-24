public class Empleado {

    private String nombre;
    private double salarioBase;

    // constructor
    public Empleado(String nombre, double salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    // getter para el salario
    public double calculaSalario() {
        return salarioBase;
    }

    // toString
    public String toString() {
        return "Empleado{" +
                "nombre: " + nombre + ", Salario Base: " + salarioBase + "}";
    }
}
