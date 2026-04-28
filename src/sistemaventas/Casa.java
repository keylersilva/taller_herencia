package sistemaventas;

public class Casa extends Propiedad {

    public Casa(double valor) {
        super(valor);
    }

    @Override
    public double calcularComision() {
        return valor * 0.05;
    }
}