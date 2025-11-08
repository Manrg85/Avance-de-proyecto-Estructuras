public class Lista {
    private Nodo inicio;

    public Lista() {
        inicio = null;
    }

    public void insertar(Tarea tarea) {
        Nodo nuevo = new Nodo(tarea);
        if (inicio == null) {
            inicio = nuevo;
        } else {
            Nodo actual = inicio;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
    }

    public void eliminar(String nombre) {
        if (inicio == null) {
            System.out.println("La lista está vacía.");
            return;
        }

        if (inicio.tarea.getNombre().equals(nombre)) {
            inicio = inicio.siguiente;
            System.out.println("Tarea eliminada.");
            return;
        }

        Nodo actual = inicio;
        while (actual.siguiente != null && !actual.siguiente.tarea.getNombre().equals(nombre)) {
            actual = actual.siguiente;
        }

        if (actual.siguiente != null) {
            actual.siguiente = actual.siguiente.siguiente;
            System.out.println("Tarea eliminada.");
        } else {
            System.out.println("Tarea no encontrada.");
        }
    }

    public void buscar(String nombre) {
        Nodo actual = inicio;
        while (actual != null) {
            if (actual.tarea.getNombre().equals(nombre)) {
                System.out.println("Tarea encontrada: " + actual.tarea);
                return;
            }
            actual = actual.siguiente;
        }
        System.out.println("Tarea no encontrada.");
    }

    public void mostrar() {
        if (inicio == null) {
            System.out.println("No hay tareas en la lista.");
            return;
        }

        Nodo actual = inicio;
        while (actual != null) {
            System.out.println(actual.tarea);
            actual = actual.siguiente;
        }
    }
}
