public class Programador  extends Empleado{

    private String lenguajeDominante;

    // constructor
    public Programador(String nombre, double salarioBase, String lenguajeDominante) {
        super(nombre, salarioBase);
        this.lenguajeDominante = lenguajeDominante;
    }

    @Override
    public double calculaSalario() {
        return super.calculaSalario() * 1.10;
    }
    @Override
    public String toString(){
        return super.toString() +
                ",Lenguaje Dominante: " + lenguajeDominante + ".";
    }
}
