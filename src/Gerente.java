public class Gerente extends Empleado{

    private String Departamento;

    public Gerente(String nombre, double salarioBase, String Departamento) {
        super(nombre, salarioBase);
        this.Departamento = Departamento;
    }

    @Override
    public double calculaSalario(){
        return super.calculaSalario() + 500;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Departamento: " + Departamento + ".";
    }
}
