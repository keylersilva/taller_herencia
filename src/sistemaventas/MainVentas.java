package sistemaventas;

public class MainVentas {

    public static void main(String[] args) {

        Propiedad casa = new Casa(100000000);
        Propiedad apto = new Apartamento(80000000);
        Propiedad lote = new Lote(50000000);

        Venta v1 = new Venta(casa);
        Venta v2 = new Venta(apto);
        Venta v3 = new Venta(lote);

        v1.mostrarComision();
        v2.mostrarComision();
        v3.mostrarComision();
    }
}