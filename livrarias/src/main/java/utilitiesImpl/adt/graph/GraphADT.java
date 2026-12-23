package utilitiesImpl.adt.graph;

import customexceptions.EmptyCollectionException;
import customexceptions.NotFoundException;
import customexceptions.NullElementException;

import java.util.Iterator;

/**
 * GraphADT define a interface para uma estrutura de dados de grafo.
 * @param <T> O tipo de dado armazenado nos vértices.
 * @param <E> O tipo de dado (payload) armazenado nas arestas.
 */
public interface GraphADT<T, E> {

    /**
     * Adiciona um vértice ao grafo.
     */
    void addVertex(T vertex) throws NullElementException;

    /**
     * Remove um vértice e todas as suas arestas incidentes.
     */
    void removeVertex(T vertex) throws EmptyCollectionException, NotFoundException;

    /**
     * Insere uma aresta entre dois vértices, associando-lhe uma informação genérica.
     * MUDANÇA: Agora aceita o parâmetro info do tipo E.
     */
    void addEdge(T vertex1, T vertex2, E info) throws EmptyCollectionException, NotFoundException;

    /**
     * Remove a aresta entre dois vértices específicos.
     */
    void removeEdge(T vertex1, T vertex2) throws EmptyCollectionException, NotFoundException;

    /**
     * Verifica se existe uma aresta entre dois vértices.
     */
    boolean containsEdge(T vertex1, T vertex2) throws EmptyCollectionException;

    /**
     * NOVO MÉTODO SUGERIDO: Devolve a informação (payload) da aresta entre dois vértices.
     * Útil para o Maze recuperar o objeto Hallway.
     */
    E getEdgeData(T vertex1, T vertex2) throws EmptyCollectionException, NotFoundException;

    /**
     * Retorna um iterador Breadth-First (Largura).
     */
    Iterator<T> iteratorBFS(T startVertex) throws EmptyCollectionException;

    /**
     * Retorna um iterador Depth-First (Profundidade).
     */
    Iterator<T> iteratorDFS(T startVertex) throws EmptyCollectionException;

    /**
     * Retorna o caminho mais curto entre dois vértices (usando BFS).
     */
    Iterator<T> iteratorShortestPath(T startVertex, T targetVertex) throws EmptyCollectionException;

    /**
     * Devolve um iterador sobre todos os elementos dos vértices.
     */
    Iterator<T> iteratorVertices();

    boolean isEmpty();

    boolean isConnected() throws EmptyCollectionException;

    int size();

    void clear();
}