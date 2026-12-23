package ui.consola;

import customexceptions.EmptyCollectionException;
import domain.character.Player;
import domain.graph.IRoom;
import domain.graph.Maze;
import engine.PlayerQueue;

import java.util.Iterator;

public interface IGameUI {

    void printGameModeMenu();

    void printMessage(String message);

    void printEditorMenu();

    void printMainMenu();

    void printMapManagerMenu();


    void printWholeGraph(Maze maze) throws EmptyCollectionException;

    void printShortestPath(Maze maze, IRoom start, IRoom end) throws EmptyCollectionException;

    void updateVisuals(Maze maze, PlayerQueue players, Player currentPlayer);
}