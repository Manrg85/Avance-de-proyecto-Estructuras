import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Pila pila = new Pila();
        Cola cola = new Cola();
        Lista lista = new Lista();

        int opcion = -1;
        do {
            System.out.println("\n===== GESTIÓN DE TAREAS =====");
            System.out.println("1. Agregar tarea urgente (Pila)");
            System.out.println("2. Agregar tarea programada (Cola)");
            System.out.println("3. Agregar tarea general (Lista)");
            System.out.println("4. Ver todas las tareas");
            System.out.println("5. Eliminar tarea (por nombre en lista)");
            System.out.println("6. Buscar tarea (por nombre en lista)");
            System.out.println("7. Sacar tarea urgente (Pop)");
            System.out.println("8. Atender tarea programada (Dequeue)");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            try {
                opcion = Integer.parseInt(br.readLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor ingresa un número válido.");
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.print("Nombre de la tarea: ");
                    String n1 = br.readLine();
                    System.out.print("Departamento: ");
                    String d1 = br.readLine();
                    pila.push(new Tarea(n1, d1, 1));
                    break;

                case 2:
                    System.out.print("Nombre de la tarea: ");
                    String n2 = br.readLine();
                    System.out.print("Departamento: ");
                    String d2 = br.readLine();
                    cola.enqueue(new Tarea(n2, d2, 2));
                    break;

                case 3:
                    System.out.print("Nombre de la tarea: ");
                    String n3 = br.readLine();
                    System.out.print("Departamento: ");
                    String d3 = br.readLine();
                    lista.insertar(new Tarea(n3, d3, 3));
                    break;

                case 4:
                    System.out.println("\n--- Tareas urgentes ---");
                    pila.mostrar();
                    System.out.println("\n--- Tareas programadas ---");
                    cola.mostrar();
                    System.out.println("\n--- Tareas generales ---");
                    lista.mostrar();
                    break;

                case 5:
                    System.out.print("Nombre de la tarea a eliminar: ");
                    String del = br.readLine();
                    lista.eliminar(del);
                    break;

                case 6:
                    System.out.print("Nombre de la tarea a buscar: ");
                    String buscar = br.readLine();
                    lista.buscar(buscar);
                    break;

                case 7:
                    Tarea t1 = pila.pop();
                    if (t1 != null) System.out.println("Tarea atendida: " + t1);
                    break;

                case 8:
                    Tarea t2 = cola.dequeue();
                    if (t2 != null) System.out.println("Tarea atendida: " + t2);
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }
}
