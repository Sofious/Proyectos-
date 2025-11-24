package Formularios;

public class clsRutina extends clsPrincipal {
    private String nivel;

    public clsRutina(int id, String nombre, int anio, String nivel) {
        super(id, nombre, anio);
        this.nivel = nivel;
    }

    public String getNivel() {
        return nivel;
    }

   public String toString() {
        return "ID: " + id + "\n" +
               "Nombre: " + nombre + "\n" +
               "Año de ingreso: " + anio + "\n" +
               "Nivel: " + nivel;
    }
}
