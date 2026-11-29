/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package colas;

/**
 * Clase que administra una estructura de datos tipo cola.
 * Controla el frente, el final y la cantidad de elementos almacenados.
 *
 * @author Daniel
 */
public class Cola {

    // Atributos de la cola
    private Nodo frente;
    private Nodo final_;
    private int tamanio;

    /**
     * Constructor de la cola.
     * Inicializa la cola sin elementos.
     */
    public Cola() {
        frente = null;
        final_ = null;
        tamanio = 0;
    }

    /**
     * Comprueba si la cola se encuentra vacia.
     *
     * @return true si esta vacia, false si contiene elementos
     */
    public boolean isEmpty() {
        return frente == null;
    }

    /**
     * Obtiene la cantidad de elementos almacenados en la cola.
     *
     * @return cantidad de elementos
     */
    public int size() {
        return tamanio;
    }

    /**
     * Inserta un nuevo elemento al final de la cola.
     *
     * @param dato valor que se desea insertar
     */
    public void enqueue(int dato) {

        // Creamos un nuevo nodo con el dato recibido
        Nodo nuevo = new Nodo(dato);

        // Verificamos si la cola esta vacia
        if (isEmpty()) {
            frente = nuevo;
        } else {
            // Conectamos el ultimo nodo con el nuevo
            final_.setSiguiente(nuevo);
        }

        // El nuevo nodo se convierte en el final
        final_ = nuevo;

        // Aumentamos la cantidad de elementos
        tamanio++;
    }

    /**
     * Elimina el elemento que se encuentra al frente de la cola.
     *
     * @return dato del nodo eliminado
     * @throws IllegalStateException si la cola esta vacia
     */
    public int dequeue() {

        // Verificamos que la cola no este vacia
        if (isEmpty()) {
            throw new IllegalStateException("La cola esta vacia");
        }

        // Guardamos el dato del nodo que vamos a eliminar
        int datoEliminado = frente.getDato();

        // El siguiente nodo se convierte en el nuevo frente
        frente = frente.getSiguiente();

        // Si ya no hay elementos, limpiamos tambien el final
        if (frente == null) {
            final_ = null;
        }

        // Disminuimos la cantidad de elementos
        tamanio--;

        // Devolvemos el dato eliminado
        return datoEliminado;
    }

    /**
     * Consulta el elemento que se encuentra al frente
     * sin eliminarlo de la cola.
     *
     * @return dato que contiene el nodo del frente
     * @throws IllegalStateException si la cola esta vacia
     */
    public int peek() {

        // Verificamos que la cola tenga elementos
        if (isEmpty()) {
            throw new IllegalStateException("La cola esta vacia");
        }

        // Devolvemos el dato que contiene el nodo del frente
        return frente.getDato();
    }
}

