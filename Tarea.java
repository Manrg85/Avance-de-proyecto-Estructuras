public class Tarea {
    private String nombre;
    private String departamento;
    private int urgencia; // 1 = alta, 2 = media, 3 = baja

    public Tarea(String nombre, String departamento, int urgencia) {
        this.nombre = nombre;
        this.departamento = departamento;
        this.urgencia = urgencia;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDepartamento() {
        return departamento;
    }

    public int getUrgencia() {
        return urgencia;
    }

    @Override
    public String toString() {
        return "Tarea: " + nombre + " | Departamento: " + departamento + " | Urgencia: " + urgencia;
    }
}
