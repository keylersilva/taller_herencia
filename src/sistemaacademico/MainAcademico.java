package sistemaacademico;

public class MainAcademico {

    public static void main(String[] args) {

        Estudiante e1 = new Estudiante("Juan", 20, 4.0);
        e1.mostrarInfo();
        e1.verificarAprobacion();

        Docente d1 = new Docente("keyler", 40, "Matemáticas");
        d1.mostrarInfo();

        Asignatura a1 = new Asignatura("Programación");
        a1.mostrarAsignatura();

        Nota nota = new Nota(3.5, 4.0, 2.5);
        System.out.println("Promedio: " + nota.calcularNotaFinal());
    }
}