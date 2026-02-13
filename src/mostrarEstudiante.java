import java.util.List;

public class mostrarEstudiante {

    public static void mostrar(List<Estudiante> estudiantes, String titulo) {
        System.out.println("=== " + titulo + " ===");
        for (int i = 0; i < estudiantes.size(); i++) {
            System.out.println((i + 1) + ". " + estudiantes.get(i));
        }
    }
}