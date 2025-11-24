
package Clases;


public class clsRevistas extends clsGeneral{
    //Atributo
    //Constructor
    public clsRevistas(String Cod, String Tit, int anio) {
        super(Cod, Tit, anio);
    }
    
    //Métodos
    public String toString()
    {
        return "ISSN: " + Codigo + "\n" +
               "Título: " + titulo + "\n" +
               "Año de publicación: " + anio_publicacion;
        
    }
}
