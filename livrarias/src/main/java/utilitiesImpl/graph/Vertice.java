package utilitiesImpl.graph;

import customexceptions.EmptyCollectionException;
import utilitiesImpl.adt.listas.UnorderedListADT;
import utilitiesImpl.arraylists.ArrayUnorderedList;

import java.util.Iterator;

public class Vertice<T, E> {

    private final T element;
    private final UnorderedListADT<Edge<T, E>> adjacentes;

    public Vertice(T element) {
        this.element = element;
        this.adjacentes = new ArrayUnorderedList<>();
    }

    public void addEdge(Edge<T, E> add) {
        this.adjacentes.addToRear(add);
    }

    public T getElement() {
        return element;
    }


    public Iterator<Edge<T, E>> getAdjacentes() {
        return this.adjacentes.iterator();
    }

    /**
     * Remove a aresta que conecta este vértice ao vértice destino fornecido.
     * * @param destination O vértice para o qual a aresta aponta.
     */
    public void removeEdge(Vertice<T, E> destination) {
        if (destination == null) {
            return;
        }

        Iterator<Edge<T, E>> it = this.adjacentes.iterator();

        while (it.hasNext()) {
            Edge<T, E> edge = it.next();

            if (edge.getTo().equals(destination)) {
                it.remove();
                return;
            }
        }
    }
}