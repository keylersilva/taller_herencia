package sistemaacademico;

public class Estudiante extends Persona {

    private double nota;

    public Estudiante(String nombre, int edad, double nota) {
        super(nombre, edad);
        this.nota = nota;
    }

    // Sobrescritura
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Nota: " + nota);
    }

    public void verificarAprobacion() {
        if (nota >= 3) {
            System.out.println("Aprobó");
        } else {
            System.out.println("Reprobó");
        }
    }
}