package sistemaacademico;

public class Asignatura {

    private String nombre;

    public Asignatura(String nombre) {
        this.nombre = nombre;
    }

    public void mostrarAsignatura() {
        System.out.println("Asignatura: " + nombre);
    }
}