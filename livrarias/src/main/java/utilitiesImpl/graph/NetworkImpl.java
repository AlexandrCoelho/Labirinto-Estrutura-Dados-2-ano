package utilitiesImpl.graph;

import customexceptions.EmptyCollectionException;
import customexceptions.NotFoundException;
import customexceptions.NullElementException;
import utilitiesImpl.adt.QueueADT;
import utilitiesImpl.adt.StackADT;
import utilitiesImpl.adt.graph.GraphADT;
import utilitiesImpl.adt.listas.UnorderedListADT;
import utilitiesImpl.arraylists.ArrayUnorderedList;
import utilitiesImpl.queues.LinkedQueue;
import utilitiesImpl.stack.LinkedStack;

import java.util.*;

/**
 * Implementação de um Grafo utilizando Listas de Adjacência.
 * T - Tipo do elemento no Vértice
 * E - Tipo do elemento na Aresta (Payload)
 */
public class NetworkImpl<T, E> implements GraphADT<T, E> {

    private UnorderedListADT<Vertice<T, E>> verticesList;
    private int size;

    public NetworkImpl() {
        this.verticesList = new ArrayUnorderedList<>();
        this.size = 0;
    }

    /**
     * Auxiliar para encontrar um vértice pelo elemento T.
     */
    private Vertice<T, E> find(T element) {
        if (element == null) {
            return null;
        }

        for (Vertice<T, E> v : verticesList) {
            if (v.getElement().equals(element)) {
                return v;
            }
        }

        return null;
    }

    @Override
    public void addVertex(T vertex) throws NullElementException {
        if (vertex == null) {
            throw new NullElementException("Elemento nulo.");
        }

        if (this.find(vertex) != null) {
            throw new IllegalArgumentException("Vértice já existe.");
        }

        this.verticesList.addToRear(new Vertice<>(vertex));
        this.size++;
    }

    @Override
    public void removeVertex(T vertex) throws EmptyCollectionException, NotFoundException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Grafo vazio.");
        }

        Vertice<T, E> toRemove = this.find(vertex);
        if (toRemove == null) {
            throw new NotFoundException("Vértice não encontrado.");
        }

        for (Vertice<T, E> v : verticesList) {
            if (!v.equals(toRemove)) {
                Iterator<Edge<T, E>> it = v.getAdjacentes();

                while (it.hasNext()) {
                    if (it.next().getTo().equals(toRemove)) {
                        it.remove();
                    }
                }
            }
        }

        verticesList.remove(toRemove);
        this.size--;
    }

    @Override
    public void addEdge(T vertex1, T vertex2, E info) throws EmptyCollectionException, NotFoundException {
        if (isEmpty()) throw new EmptyCollectionException("Grafo vazio.");

        Vertice<T, E> v1 = find(vertex1);
        Vertice<T, E> v2 = find(vertex2);

        if (v1 == null || v2 == null) throw new NotFoundException("Vértice(s) não encontrado(s).");
        if (v1.equals(v2)) throw new IllegalArgumentException("Self-loops não permitidos.");

        // Adiciona aresta bidirecional com a informação genérica E
        v1.addEdge(new Edge<>(v1, v2, info));
        v2.addEdge(new Edge<>(v2, v1, info));
    }

    @Override
    public void removeEdge(T vertex1, T vertex2) throws EmptyCollectionException, NotFoundException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Grafo vazio.");
        }

        Vertice<T, E> v1 = this.find(vertex1);
        Vertice<T, E> v2 = this.find(vertex2);

        if (v1 == null || v2 == null) {
            throw new NotFoundException("Vértice(s) não encontrado(s).");
        }

        v1.removeEdge(v2);
        v2.removeEdge(v1);
    }

    @Override
    public boolean containsEdge(T vertex1, T vertex2) throws EmptyCollectionException {
        if (isEmpty()) throw new EmptyCollectionException("Grafo vazio.");

        Vertice<T, E> v1 = find(vertex1);
        if (v1 == null) return false;

        Iterator<Edge<T, E>> it = v1.getAdjacentes();
        while (it.hasNext()) {
            if (it.next().getTo().getElement().equals(vertex2)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public E getEdgeData(T vertex1, T vertex2) throws EmptyCollectionException, NotFoundException {

        if (this.isEmpty()) {
            throw new EmptyCollectionException("O grafo está vazio.");
        }

        Vertice<T, E> v1 = this.find(vertex1);
        Vertice<T, E> v2 = this.find(vertex2);

        if (v1 == null || v2 == null) {
            throw new NotFoundException("Um ou ambos os vértices não existem no grafo.");
        }

        Iterator<Edge<T, E>> it = v1.getAdjacentes();

        while (it.hasNext()) {
            Edge<T, E> edge = it.next();

            if (edge.getTo().equals(v2)) {
                return edge.getInfo();
            }
        }

        throw new NotFoundException("Não existe uma aresta entre os vértices fornecidos.");
    }

    @Override
    public Iterator<T> iteratorBFS(T start) throws EmptyCollectionException {
        Vertice<T, E> startV = this.find(start);

        if (startV == null) {
            throw new EmptyCollectionException("Vértice inicial não encontrado.");
        }

        UnorderedListADT<T> result = new ArrayUnorderedList<>();
        QueueADT<Vertice<T, E>> queue = new LinkedQueue<>();
        UnorderedListADT<Vertice<T, E>> visited = new ArrayUnorderedList<>();

        queue.enqueue(startV);
        visited.addToRear(startV);

        while (!queue.isEmpty()) {
            Vertice<T, E> current = queue.dequeue();
            result.addToRear(current.getElement());

            Iterator<Edge<T, E>> it = current.getAdjacentes();
            while (it.hasNext()) {
                Vertice<T, E> adj = it.next().getTo();
                if (!visited.contains(adj)) {
                    visited.addToRear(adj);
                    queue.enqueue(adj);
                }
            }
        }

        return result.iterator();
    }

    @Override
    public Iterator<T> iteratorDFS(T start) throws EmptyCollectionException {
        Vertice<T, E> startV = find(start);
        if (startV == null) throw new EmptyCollectionException("Vértice não encontrado.");

        UnorderedListADT<T> result = new ArrayUnorderedList<>();
        StackADT<Vertice<T, E>> stack = new LinkedStack<>();
        UnorderedListADT<Vertice<T, E>> visited = new ArrayUnorderedList<>();

        stack.push(startV);

        while (!stack.isEmpty()) {
            Vertice<T, E> current = stack.pop();


            if (!visited.contains(current)) {
                visited.addToRear(current);
                result.addToRear(current.getElement());

                Iterator<Edge<T, E>> it = current.getAdjacentes();
                while (it.hasNext()) {
                    Vertice<T, E> adj = it.next().getTo();

                    if (!visited.contains(adj)) {
                        stack.push(adj);
                    }
                }
            }
        }

        return result.iterator();
    }

    @Override
    public Iterator<T> iteratorShortestPath(T start, T end) throws EmptyCollectionException {
        Vertice<T, E> startV = find(start);
        Vertice<T, E> endV = find(end);

        if (startV == null || endV == null) {
            throw new EmptyCollectionException("Vértice(s) inexistente(s).");
        }

        QueueADT<Vertice<T, E>> queue = new LinkedQueue<>();

        Set<Vertice<T, E>> visited = new HashSet<>();
        Map<Vertice<T, E>, Vertice<T, E>> parent = new HashMap<>();

        queue.enqueue(startV);
        visited.add(startV);
        parent.put(startV, null);

        boolean found = false;

        while (!queue.isEmpty()) {
            Vertice<T, E> current = queue.dequeue();

            if (current.equals(endV)) {
                found = true;
                break;
            }

            Iterator<Edge<T, E>> it = current.getAdjacentes();
            while (it.hasNext()) {
                Vertice<T, E> adj = it.next().getTo();

                if (!visited.contains(adj)) {
                    visited.add(adj);
                    parent.put(adj, current);
                    queue.enqueue(adj);
                }
            }
        }

        if (!found) {
            return new ArrayUnorderedList<T>().iterator();
        }

        UnorderedListADT<T> path = new ArrayUnorderedList<>();
        for (Vertice<T, E> cur = endV; cur != null; cur = parent.get(cur)) {
            path.addToFront(cur.getElement());
        }

        return path.iterator();
    }


    @Override
    public boolean isConnected() throws EmptyCollectionException {
        if (isEmpty()) {
            return false;
        }

        if (size == 1) {
            return true;
        }

        Iterator<T> it = iteratorBFS(verticesList.first().getElement());
        int count = 0;
        while (it.hasNext()) {
            it.next();
            count++;
        }

        return count == size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void clear() {
        this.verticesList = new ArrayUnorderedList<>();
        this.size = 0;
    }

    @Override
    public Iterator<T> iteratorVertices() {
        UnorderedListADT<T> result = new ArrayUnorderedList<>();

        for (Vertice<T, E> v : verticesList) {
            result.addToRear(v.getElement());
        }

        return result.iterator();
    }
}