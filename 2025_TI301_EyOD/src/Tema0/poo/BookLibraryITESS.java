/*
* ITESS-TICS 2025 ESTRUCTURA Y ORGANIZACION DE DATOS
* Periodo Agosto- Diciembre 2025
* Docente: Francisco Javier Montecillo Puente
* Descripción: Creando una biblioteca
* Programador: Kevin Carrillo Bautista
* Email: TI24110175@itess.edu.mx
* Fecha: 23/09/2025
*/

package Tema0.poo;

/**
 *
 * @author kevin
 */
public class BookLibraryITESS implements BookInterface{
    
    private String title;
    private String author;
    private int quantity;

    public BookLibraryITESS(String title, String author, int quantity) {
        this.title = title;
        this.author = author;
        this.quantity = quantity;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getQuantity() {
        return quantity;
    }
    
    public void addQuantity(int quantity) {
        if (quantity > 0)
        this.quantity += quantity;
    }
    @Override
    public boolean isAvailable() {
        if (quantity > 0)
            return true;
        
        return false;
    }

    @Override
    public void lend() {
        if (isAvailable())
            quantity--;
    }

    @Override
    public void returnBack() {
        quantity++;
    }

    @Override
    public String toString() {
        return "BookLibraryITESS{" + "title=" + title + ", author=" + author + ", quantity=" + quantity + '}';
    }
}
