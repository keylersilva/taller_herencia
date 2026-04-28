package sistemaventas;

public class Apartamento extends Propiedad {

    public Apartamento(double valor) {
        super(valor);
    }

    @Override
    public double calcularComision() {
        return valor * 0.04;
    }
}