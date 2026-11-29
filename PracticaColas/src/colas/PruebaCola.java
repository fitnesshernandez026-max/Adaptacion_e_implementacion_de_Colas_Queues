/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package colas;

/**
 * Clase para probar el funcionamiento de la cola.
 *
 * @author Daniel
 */
public class PruebaCola {

    public static void main(String[] args) {

        // Creamos un objeto de tipo Cola
        Cola cola = new Cola();

        // Comprobamos si la cola esta vacia
        System.out.println("¿La cola esta vacia? " + cola.isEmpty());

        // Insertamos tres elementos en la cola
        cola.enqueue(10);
        cola.enqueue(20);
        cola.enqueue(30);

        System.out.println("\nElementos insertados: 10, 20 y 30");

        // Mostramos la cantidad de elementos
        System.out.println("Tamaño actual: " + cola.size());

        // Consultamos el elemento que esta al frente
        System.out.println("Elemento al frente: " + cola.peek());

        // Eliminamos el primer elemento de la cola
        System.out.println("Elemento eliminado: " + cola.dequeue());

        // Consultamos el nuevo elemento del frente
        System.out.println("Nuevo elemento al frente: " + cola.peek());

        // Mostramos el tamaño despues de eliminar
        System.out.println("Tamaño actual: " + cola.size());

        // Eliminamos los elementos restantes
        System.out.println("\nEliminando los elementos restantes:");
        System.out.println(cola.dequeue());
        System.out.println(cola.dequeue());

        // Comprobamos si la cola quedo vacia
        System.out.println("\n¿La cola esta vacia? " + cola.isEmpty());
        System.out.println("Tamaño final: " + cola.size());

        // Intentamos eliminar un elemento de una cola vacia
        try {
            cola.dequeue();
        } catch (IllegalStateException error) {
            System.out.println("Error controlado: " + error.getMessage());
        }

        // Intentamos consultar el frente de una cola vacia
        try {
            cola.peek();
        } catch (IllegalStateException error) {
            System.out.println("Error controlado: " + error.getMessage());
        }
    }
}
