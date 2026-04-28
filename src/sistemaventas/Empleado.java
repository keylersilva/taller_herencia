package sistemaventas;

public class Empleado {

    private String nombre;

    public Empleado(String nombre) {
        this.nombre = nombre;
    }

    public void mostrarEmpleado() {
        System.out.println("Empleado: " + nombre);
    }
}