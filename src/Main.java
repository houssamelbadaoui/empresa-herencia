import java.sql.SQLOutput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Empleado empleado = new Empleado("Carlos", 1500);
        Programador programador = new Programador("Ana", 2000, "Java");
        Gerente gerente = new Gerente("Luis", 3000, "Ventas");

        System.out.println(empleado);
        System.out.println("Salario Final: " + empleado.calculaSalario() + "$.");

        System.out.println(programador);
        System.out.println("Salario Final: " + programador.calculaSalario() + "$.");

        System.out.println(gerente);
        System.out.println("Salario Final: " + gerente.calculaSalario() + "$.");
    }
}