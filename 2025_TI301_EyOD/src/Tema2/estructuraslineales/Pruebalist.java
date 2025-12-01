// Fig. 16.3: Pruebalist.java
// Uso de objetos List, LinkedList y ListIterator.
import java.util.List;
import java.util.LinkedList;
import java.util.ListIterator;

public class Pruebalist
{
    public static void main(String[] args)
    {
        // agrega elementos de colores a listal
        String[] colores =
        {"negro", "amarillo", "verde", "azu1", "violeta", "plateado"};
        List<String> listal = new LinkedList<>();

        for (String color : colores)
            listal.add(color);

        // agrega elementos de colores2 a lista2
        String[] colores2 =
        {"dorado", "blanco", "cafe", "azu1", "gris", "plateado"};
        List<String> lista2 = new LinkedList<>();

        for (String color : colores2)
            lista2.add(color);

        listal.addAll(lista2); // concatena las listas
        lista2 = null; // libera los recursos
        imprimirLista(listal); // imprime los elementos de listal

        convertirCadenasAMayusculas(listal); // convierte cadena a mayúsculas
        imprimirLista(listal); // imprime los elementos de listal

        System.out.printf("%nEliminando elementos 4 a 6...");
        eliminarElementos(listal, 4, 7); // elimina los elementos 4 a 6 de la lista
        imprimirLista(listal); // imprime los elementos de listal
        imprimirListaInversa(listal); // imprime la lista en orden inverso
    }

    // imprime el contenido del objeto List
    private static void imprimirLista(List<String> lista)
    {
        System.out.printf("%nlista:%n");

        for (String color : lista)
            System.out.printf("%s ", color);

        System.out.println();
    }

    // localiza los objetos String y los convierte a mayúsculas
    private static void convertirCadenasAMayusculas(List<String> lista)
    {
        ListIterator<String> iterador = lista.listIterator();

        while (iterador.hasNext())
        {
            String color = iterador.next(); // obtiene elemento
            iterador.set(color.toUpperCase());
        }
    }

    // obtiene sublista y utiliza el método clear para eliminar los elementos de la misma
    private static void eliminarElementos(List<String> lista, int inicio, int fin)
    {
        lista.subList(inicio, fin).clear(); // elimina los elementos
    }

    // imprime la lista inversa
    private static void imprimirListaInversa(List<String> lista)
    {
        ListIterator<String> iterador = lista.listIterator(lista.size());
        System.out.printf("%nlista inversa:%n");
        // imprime la lista en orden inverso
        while (iterador.hasPrevious())
            System.out.printf("%s ", iterador.previous());
    }
} // fin de la clase Pruebalist