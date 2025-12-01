/*
* ITESS-TICS Estructura y Organizacion de Datos
* Agosto Diciembre 2025
* Docente: Francisco Javier Montecillo Puente
* Tema 3. Estructuras no Lineales
*         Adjacency List for a Tree Test
* Problema: Dado un arreglo sumar sus elementos
* Programador: Kevin Carrillo Bautista
* Fecha: 26 noviembre 2025
*
*/
package Tema3_estructurasnolineales;

public class GraphAdjacencyListTest {
    public static void main(String[] args) {
        GraphAdjacencyList tree = new GraphAdjacencyList(7);
        
        tree.addEdge(0, 1);
        tree.addEdge(0, 2);
        tree.addEdge(1, 3);
        tree.addEdge(1, 4);
        tree.addEdge(2, 5);
        tree.addEdge(2, 6);
        
        tree.printGraph();
        
        System.out.println("depth(5): " + tree.depth(5));
    }
}
