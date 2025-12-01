/*
* ITESS-TICS 2025 ESTRUCTURA Y ORGANIZACION DE DATOS
* Periodo Agosto- Diciembre 2025
* Docente: Francisco Javier Montecillo Puente
* Descripción: Creando una clase BookLibraryITESSTest
* Programador: Kevin Carrillo Bautista
* Email: TI24110175@itess.edu.mx
* Fecha: 23/09/2025
*/
package Tema0.poo;

public class BookLibraryITESSTest {
    public static void main (String[] args) {
        //Probar el constructor
        BookLibraryITESS aBook = new BookLibraryITESS("Java", "Deithel", 4);
        System.out.println(aBook.toString());
        
        //Probar getters
        System.out.println("getTitle(): " + aBook.getTitle());   
        System.out.println("getAuthor(): " + aBook.getAuthor());
        System.out.println("getQuantity(): " + aBook.getQuantity());
        
        //Probar isAvailable
        System.out.println("isAvailable(): " + aBook.isAvailable());
        
        //Probar lend
        System.out.println("Prestando...");
        aBook.lend();
        System.out.println("quantity: " + aBook.getQuantity());
        
        System.out.println("Prestando...");
        aBook.lend();
        System.out.println("quantity: " + aBook.getQuantity());
        
        System.out.println("Prestando...");
        aBook.lend();
        System.out.println("quantity: " + aBook.getQuantity());
        
        System.out.println("Prestando...");
        aBook.lend();
        System.out.println("quantity: " + aBook.getQuantity());
        
        //test returnBack()
        System.out.println("ReturningBack");
        aBook.returnBack();
        System.out.println("quantity: " + aBook.getQuantity());
        
        //test BookInterface !!!
        BookInterface iBook = aBook;
        System.out.println("isAvailable(): " + iBook.isAvailable());
        
        iBook.lend();
        System.out.println("isAvailable():" + iBook.isAvailable());
        
        iBook.returnBack();
        System.out.println("isAvailable():" + iBook.isAvailable());

    }
}
