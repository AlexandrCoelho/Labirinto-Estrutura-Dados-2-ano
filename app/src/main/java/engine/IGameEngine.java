package engine;

import customexceptions.EmptyCollectionException;
import domain.character.Player;

/**
 * Public API for controlling a game execution.
 */
public interface IGameEngine {

    /**
     * Starts the full game loop until the game ends or maximum turns are reached.
     */
    void start() throws EmptyCollectionException;


    /**
     * Gets the winner of the game.
     * @throws EmptyCollectionException if internal collections fail.
     */
    Player getWinner() throws EmptyCollectionException;

}
