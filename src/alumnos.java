public class alumnos{
    public String nombre;
    public int id;
    public double calificacion;
    public alumnos(int id, String nombre, double calificacion) {
        this.nombre = nombre;
        this.id = id;
        this.calificacion = calificacion;
    }

    @Override
    public String toString() {
        return "alumno{" + "id=" + id + ", nombre='" + nombre + '\'' +
                ", calificacion=" + calificacion +
                '}';
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getCalificacion() {
        return this.calificacion;
    }

    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }


}
