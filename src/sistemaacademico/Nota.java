package sistemaacademico;

public class Nota implements Evaluable {

    private double n1, n2, n3;

    public Nota(double n1, double n2, double n3) {
        this.n1 = n1;
        this.n2 = n2;
        this.n3 = n3;
    }

    @Override
    public double calcularNotaFinal() {
        return (n1 + n2 + n3) / 3;
    }
}