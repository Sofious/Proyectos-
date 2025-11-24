
package Clases;

import javax.swing.JOptionPane;


public class clsLibros extends clsGeneral{

    //Atributos
    public static boolean Prestado;
    
      //Constructor 
    public clsLibros()
    {}
    
     public clsLibros(boolean Pres) {
                Prestado=Pres;
    }
  
   //Métodos
    public String toString()
    {
        String Pres_;
        
        if (Prestado == false)
           Pres_="Prestado"    ;
        else
           Pres_="Disponible"    ; 
        
        return "ISBN: " + Codigo + "\n" +
               "Título: " + titulo + "\n" +
               "Año de publicación: " + anio_publicacion + "\n" + 
               "se encuentra " + Pres_;
    }
    
    
}
