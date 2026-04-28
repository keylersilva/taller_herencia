package sistemaventas;

public class Lote extends Propiedad {

    public Lote(double valor) {
        super(valor);
    }

    @Override
    public double calcularComision() {
        return valor * 0.03;
    }
}