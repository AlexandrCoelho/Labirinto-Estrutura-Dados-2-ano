package utilitiesImpl.graph;


public class Edge<T, E> {
    private Vertice<T, E> verticeFrom;
    private Vertice<T, E> verticeTo;
    private E hallway;

    public Edge(Vertice<T, E> verticeA, Vertice<T, E> verticeB, E hallway) {
        this.verticeFrom = verticeA;
        this.verticeTo = verticeB;
        this.hallway = hallway;
    }

    public Vertice<T, E> getFrom() {
        return this.verticeFrom;
    }

    public Vertice<T, E> getTo() {
        return this.verticeTo;
    }

    public E getInfo() {
        return this.hallway;
    }
}
