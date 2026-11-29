/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package colas;

/**
 * Clase que representa un nodo de la cola.
 * Cada nodo almacena un dato y una referencia al siguiente nodo.
 *
 * @author Daniel
 */
public class Nodo {

    // Atributos del nodo
    private int dato;
    private Nodo siguiente;

    /**
     * Constructor que inicializa el nodo.
     *
     * @param datoEntrada valor que almacenara el nodo
     */
    public Nodo(int datoEntrada) {
        dato = datoEntrada;
        siguiente = null;
    }

    // Metodo para obtener el dato
    public int getDato() {
        return dato;
    }

    // Metodo para modificar el dato
    public void setDato(int datoEntrada) {
        dato = datoEntrada;
    }

    // Metodo para obtener el siguiente nodo
    public Nodo getSiguiente() {
        return siguiente;
    }

    // Metodo para modificar la referencia al siguiente nodo
    public void setSiguiente(Nodo siguienteNodo) {
        siguiente = siguienteNodo;
    }
}
