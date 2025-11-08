public class Cola {
    private Nodo frente;
    private Nodo fin;

    public Cola() {
        frente = fin = null;
    }

    public void enqueue(Tarea tarea) {
        Nodo nuevo = new Nodo(tarea);
        if (fin == null) {
            frente = fin = nuevo;
        } else {
            fin.siguiente = nuevo;
            fin = nuevo;
        }
    }

    public Tarea dequeue() {
        if (frente == null) {
            System.out.println("La cola está vacía.");
            return null;
        }
        Tarea tarea = frente.tarea;
        frente = frente.siguiente;
        if (frente == null) fin = null;
        return tarea;
    }

    public Tarea front() {
        if (frente == null) {
            System.out.println("La cola está vacía.");
            return null;
        }
        return frente.tarea;
    }

    public void mostrar() {
        if (frente == null) {
            System.out.println("No hay tareas programadas.");
            return;
        }
        Nodo actual = frente;
        while (actual != null) {
            System.out.println(actual.tarea);
            actual = actual.siguiente;
        }
    }

    public boolean estaVacia() {
        return frente == null;
    }
}
