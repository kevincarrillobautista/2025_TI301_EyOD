 /*
*ITESS-TICS 20225 Estructura y Organización de Datos
*Agosto Dicimebre 2025
*Docente:Francisco Javier Montecillo Puente
*Descripción:Unidad 3 estructura no lineales 
        3.1 recursividad
*objetivo: Clase de testeo
*Programador: Kevin Carrillo Bautista
*Fecha:30/11/2025
 */
package recursividad;

public class recursionSumaTest {
    public static void main(String[] args) {
        
int resultado1 = recursionSuma.lineaSuma(new int []{10,20,30}, 3);
        System.out.println(resultado1);
int resultado2 = recursionSuma.lineaSuma(new int []{111,222,333}, 3);
        System.out.println(resultado2);
int resultado3 = recursionSuma.lineaSuma(new int []{8,8}, 2);
        System.out.println(resultado3); 
        
    }
    
}
