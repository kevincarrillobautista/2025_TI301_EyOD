/*
* ITESS-TICS Estructura y Organizacion de Datos
* Agosto Diciembre 2025
* Docente: Francisco Javier Montecillo Puente
* Tema 3. Estructuras no Lineales
*      3.1 Recursividad
* Problema: Dado una longitud L & (MTL) Major Tick Length. Construir la regla
* Programador: Kevin Carrillo Bautista
* Fecha: 19 noviembre 2025
*
*/
package Tema3_estructurasnolineales;

public class DrawingEnglishRuler {
    
    public static void drawRuler(int nInches, int majorLength) {
        drawLine(majorLength, 0);    // draw inch 0 line and label
        for (int j = 1; j <= nInches; j++) {
            drawInterval(majorLength - 1);    // draw interior ticks for inch
            drawLine(majorLength, j);    // draw inch j line and label
        }
    }

  
  private static void drawInterval(int centralLength) {
        if (centralLength >= 1) {
            drawInterval(centralLength - 1);    // recursively draw top interval
            drawLine(centralLength);    // draw center tick line (without label)
            drawInterval(centralLength - 1);    // recursively draw bottom interval
        }
        // otherwise, do nothing
    }

    private static void drawLine(int tickLength, int tickLabel) {
        for (int j = 0; j < tickLength; j++) 
            System.out.print("-");
        
        if (tickLabel >= 0) 
            System.out.print(" " + tickLabel);
        
        System.out.print("\n");
    }

    /** Draws a line with the given tick length (but no label). */
    private static void drawLine(int tickLength) {
        drawLine(tickLength, -1);
    }

    // Método main para probar el código
    public static void main(String[] args) {
        System.out.println("Ruler de 2 pulgadas:");
        drawRuler(2, 4);
        
        System.out.println("\nRuler de 1 pulgada:");
        drawRuler(1, 3);
    }
}

