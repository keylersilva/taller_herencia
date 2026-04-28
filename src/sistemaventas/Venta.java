package sistemaventas;

public class Venta {

    private Propiedad propiedad;

    public Venta(Propiedad propiedad) {
        this.propiedad = propiedad;
    }

    public void mostrarComision() {
        System.out.println("Comisión: " + propiedad.calcularComision());
    }
}