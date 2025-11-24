package Formularios;

public class clsAtleta extends clsPrincipal {
    private boolean activo;

    public clsAtleta(int id, String nombre, int anio, boolean activo) {
        super(id, nombre, anio);
        this.activo = activo;
    }

    public void suspender() {
        this.activo = false;
    }

    public void reactivar() {
        this.activo = true;
    }

    public boolean estaActivo() {
        return activo;
    }
    
    public String toString() {
        String estado;
        if (activo) {
            estado = "ACTIVO";
        } else {
            estado = "SUSPENDIDO";
        }
        
        return "ID: " + id + "\n" +
               "Nombre: " + nombre + "\n" +
               "Año de ingreso: " + anio + "\n" +
               "Estado: " + estado;
    }
}
