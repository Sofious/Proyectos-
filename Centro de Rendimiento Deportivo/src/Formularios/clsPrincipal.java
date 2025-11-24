package Formularios;

public class clsPrincipal
{
    protected int id;
    protected String nombre;
    protected int anio;

    public clsPrincipal(int id, String nombre, int anio) {
        this.id = id;
        this.nombre = nombre;
        this.anio = anio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }
    
    

    public String toString() {
        return "/nID: " + id +
                ", /nNombre: " + nombre + 
                ", /nAño de ingreso: " + anio;
    }
}
