import java.util.*;

public class ObjetosPersonalizados210 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<Estudiante> Listado = new ArrayList<>();

        Listado.add(new Estudiante("Pablo", "Herrero", 19));
        Listado.add(new Estudiante("Juan", "Garcia", 30));
        Listado.add(new Estudiante("Diana", "Lopez", 14));
        Listado.add(new Estudiante("Parmela", "Dolores", 43));

        boolean continuar = true;
        while (continuar == true) {
            System.out.println("\n=-=ACCIONES QUE PUEDES HACER=-=");
            System.out.println("1. Ordenar por nombre (A-Z)");
            System.out.println("2. Ordenar por nombre (Z-A)");
            System.out.println("3. Ordenar por edad (menor a mayor)");
            System.out.println("4. Ordenar por edad (mayor a menor)");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            try {
                int opcion = Integer.parseInt(sc.nextLine());

                /*Collections.sort() es un metodo estatico de la clase Collections que ordena una lista en su lugar
                List<Integer> numeros = Arrays.asList(5, 2, 8, 1);
                    Collections.sort(numeros);
                    // Resultado: [1, 2, 5, 8]
                 */



                switch (opcion) {
                    case 1:
                        Collections.sort(Listado, Comparator.comparing(Estudiante::getNombre));
                          /*Comparator.comparing(Estudiante::getNombre)
                             Extrae el nombre de cada estudiante y los compara alfabéticamente
                          */
                        mostrarEstudiante.mostrar(Listado, "ORDENADOS POR NOMBRE (A-Z)");
                        break;

                    case 2:
                        Collections.sort(Listado, Comparator.comparing(Estudiante::getNombre).reversed());
                        //reversed creo que no hace falta decir nada al respecto
                        mostrarEstudiante.mostrar(Listado, "ORDENADOS POR NOMBRE (Z-A)");
                        break;

                    case 3:
                        Collections.sort(Listado, Comparator.comparingInt(Estudiante::getEdad));
                        mostrarEstudiante.mostrar(Listado, "ORDENADOS POR EDAD (MENOR A MAYOR)");
                        break;

                    case 4:
                        Collections.sort(Listado, Comparator.comparingInt(Estudiante::getEdad).reversed());
                        mostrarEstudiante.mostrar(Listado, "ORDENADOS POR EDAD (MAYOR A MENOR)");
                        break;

                    case 0:
                        System.out.println("¡Adios inutil!");
                        continuar = false;
                        break;

                    default:
                        System.out.println("Opción inválida. Por favor elige del 0 al 4.");
                        break;
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Debes ingresar un número válido.");
            }
        }

        sc.close();
    }
}