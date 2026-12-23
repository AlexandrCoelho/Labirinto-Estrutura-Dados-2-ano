package domain.graph;


import customexceptions.EmptyCollectionException;
import customexceptions.NotFoundException;
import domain.events.IEvent;
import utilitiesImpl.adt.graph.GraphADT;
import utilitiesImpl.adt.listas.UnorderedListADT;
import utilitiesImpl.arraylists.ArrayUnorderedList;
import utilitiesImpl.graph.NetworkImpl;

import java.util.Iterator;

/**
 * Representa a estrutura física do mapa do jogo (O Labirinto).
 * O Grafo utiliza IRoom como vértices e Hallway como informação das arestas.
 */
public class Maze {

    private final GraphADT<IRoom, Hallway> graph;

    public Maze() {
        this.graph = new NetworkImpl<>();
    }

    /**
     * Adiciona um novo quarto ao labirinto.
     */
    public void addRoom(IRoom room) {
        if (room == null) {
            return;
        }

        try {
            this.graph.addVertex(room);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Duplicate Room");
        }
    }

    /**
     * Remove um quarto pelo ID.
     * Ao remover o vértice, o grafo remove automaticamente as arestas (Hallways) associadas.
     */
    public boolean removeRoom(String id) throws EmptyCollectionException {
        IRoom room = this.getRoom(id);
        if (room == null) {
            return false;
        }

        try {
            this.graph.removeVertex(room);
            return true;
        } catch (NotFoundException e) {
            return false;
        }
    }

    /**
     * Procura um quarto pelo ID.
     */
    public IRoom getRoom(String id) {
        Iterator<IRoom> iterator = this.graph.iteratorVertices();

        while (iterator.hasNext()) {
            IRoom room = iterator.next();

            if (room.getId().equals(id)) {
                return room;
            }
        }

        return null;
    }

    /**
     * Cria uma ligação (Hallway) entre dois quartos.
     * O objeto Hallway é agora guardado dentro da aresta do grafo.
     */
    public void addHallway(IRoom roomA, IRoom roomB, IEvent event) throws EmptyCollectionException {
        if (roomA == null || roomB == null || roomA.equals(roomB)) {
            return;
        }

        this.graph.addEdge(roomA, roomB, new Hallway(roomA, roomB, event));
    }

    /**
     * Remove a ligação específica entre dois quartos.
     */
    public void removeHallway(IRoom roomA, IRoom roomB) throws EmptyCollectionException {
        this.graph.removeEdge(roomA, roomB);
    }

    /**
     * Encontra o objeto Hallway que liga dois quartos.
     */
    public Hallway getHallway(IRoom a, IRoom b) {
        try {
            return this.graph.getEdgeData(a, b);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Retorna um iterador com todos os vizinhos de um quarto.
     */
    public Iterator<IRoom> getNeighbors(IRoom room) throws EmptyCollectionException {
        UnorderedListADT<IRoom> neighbors = new ArrayUnorderedList<>();
        Iterator<IRoom> iterator = this.graph.iteratorVertices();

        while (iterator.hasNext()) {
            IRoom neighbor = iterator.next();

            if (this.graph.containsEdge(room, neighbor)) {
                neighbors.addToRear(neighbor);
            }
        }

        return neighbors.iterator();
    }

    /**
     * Retorna todos os corredores únicos no labirinto.
     */
    public Iterator<Hallway> getHallwayList() throws EmptyCollectionException {
        UnorderedListADT<Hallway> allHallways = new ArrayUnorderedList<>();
        UnorderedListADT<IRoom> visited = new ArrayUnorderedList<>();

        Iterator<IRoom> roomIt = this.graph.iteratorVertices();

        while (roomIt.hasNext()) {
            IRoom currentRoom = roomIt.next();
            visited.addToRear(currentRoom);

            Iterator<IRoom> neighbors = this.getNeighbors(currentRoom);

            while (neighbors.hasNext()) {
                IRoom neighbor = neighbors.next();

                if (!visited.contains(neighbor)) {
                    allHallways.addToRear(this.getHallway(currentRoom, neighbor));
                }
            }
        }

        return allHallways.iterator();
    }

    /**
     * Valida se o labirinto é jogável (conectado, com 1 tesouro e pelo menos 1 entrada).
     */
    public boolean isValid() throws EmptyCollectionException {
        if (this.graph.isEmpty() || !this.graph.isConnected()) {
            return false;
        }

        int treasures = 0;
        int entrances = 0;

        Iterator<IRoom> it = this.graph.iteratorVertices();
        while (it.hasNext()) {
            IRoom room = it.next();

            if (room.getType() == RoomType.TREASURE) {
                treasures++;
            }
            if (room.getType() == RoomType.ENTRANCE) {
                entrances++;
            }
        }

        return treasures == 1 && entrances >= 1;
    }


    public IRoom getTreasure() {
        Iterator<IRoom> iterator = this.graph.iteratorVertices();

        while (iterator.hasNext()) {
            IRoom room = iterator.next();

            if (room.getType() == RoomType.TREASURE) {
                return room;
            }
        }

        return null;
    }

    public Iterator<IRoom> getEntrances() {
        Iterator<IRoom> iterator = this.graph.iteratorVertices();
        UnorderedListADT<IRoom> entrances = new ArrayUnorderedList<>();

        while (iterator.hasNext()) {
            IRoom room = iterator.next();

            if (room.getType() == RoomType.ENTRANCE) {
                entrances.addToRear(room);
            }
        }

        return entrances.iterator();
    }

    public Iterator<IRoom> shortestPath(IRoom start, IRoom end) throws EmptyCollectionException {
        return graph.iteratorShortestPath(start, end);
    }

    public int size() {
        return this.graph.size();
    }

    /**
     * Method that measure the path between two rooms.
     *
     * @return The number os steps.

     * @throws EmptyCollectionException If there is an error accessing collections.

     */

    public int measurePath(IRoom from, IRoom to) throws EmptyCollectionException {

        Iterator<IRoom> iterator = this.shortestPath(from, to);


        //inclui origem && destino

        int steps = -1;

        while (iterator.hasNext()) {

            iterator.next();

            steps++;

        }


        return steps;

    }


    public Iterator<IRoom> getAllRoom() {

        return this.graph.iteratorVertices();

    }

}

    