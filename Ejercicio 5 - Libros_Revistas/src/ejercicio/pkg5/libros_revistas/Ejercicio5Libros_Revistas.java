
package ejercicio.pkg5.libros_revistas;

import Clases.clsGeneral;
import Clases.clsLibros;
import javax.swing.JOptionPane;


public class Ejercicio5Libros_Revistas {

 
    public static void main(String[] args) {
        String codigo="", titulo, anio;
        boolean estado=false;
        int tipo_publi;
        
       
        tipo_publi = Integer.parseInt(JOptionPane.showInputDialog
        ("Indique el tipo de publicaciòn: \n1- Libro \n2-Revista"));
        
        switch (tipo_publi)
        {
            case 1:
                codigo = JOptionPane.showInputDialog("Ingrese el ISBN:");
                estado =  Boolean.parseBoolean(JOptionPane.showInputDialog("¿Libro disponible?:"));
               //clsLibros objLib = new clsLibros(estado);
                
                break;
            case 2:
                codigo = JOptionPane.showInputDialog("Ingrese el ISSN:");
                break;
            default:
                JOptionPane.showMessageDialog(null, "Opción inválida");
        }
        titulo = JOptionPane.showInputDialog("Ingrese el titulo de la publicación:");
        anio = JOptionPane.showInputDialog("Ingrese el año de publicación:");
        
         //Creando instancia de la clase
        clsGeneral objGen = new clsGeneral(codigo, titulo, Integer.parseInt(anio));
        clsLibros objLib = new clsLibros(estado);
        JOptionPane.showMessageDialog(null,objLib.toString());
     
    }
    
}
