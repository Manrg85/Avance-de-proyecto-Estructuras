public class Pila {
    private Nodo cima;

    public Pila() {
        cima = null;
    }

    public void push(Tarea tarea) {
        Nodo nuevo = new Nodo(tarea);
        nuevo.siguiente = cima;
        cima = nuevo;
    }

    public Tarea pop() {
        if (cima == null) {
            System.out.println("La pila está vacía.");
            return null;
        }
        Tarea tarea = cima.tarea;
        cima = cima.siguiente;
        return tarea;
    }

    public Tarea peek() {
        if (cima == null) {
            System.out.println("La pila está vacía.");
            return null;
        }
        return cima.tarea;
    }

    public void mostrar() {
        if (cima == null) {
            System.out.println("No hay tareas urgentes.");
            return;
        }
        Nodo actual = cima;
        while (actual != null) {
            System.out.println(actual.tarea);
            actual = actual.siguiente;
        }
    }

    public boolean estaVacia() {
        return cima == null;
    }
}
