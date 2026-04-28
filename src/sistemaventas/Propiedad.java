package sistemaventas;

public abstract class Propiedad implements Calculable {

    protected double valor;

    public Propiedad(double valor) {
        this.valor = valor;
    }
}