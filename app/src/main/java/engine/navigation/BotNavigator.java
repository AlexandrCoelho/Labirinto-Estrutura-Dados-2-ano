package engine.navigation;

import customexceptions.EmptyCollectionException;
import domain.character.Player;
import domain.graph.IRoom;
import domain.graph.RoomType;
import utilitiesImpl.adt.QueueADT;
import utilitiesImpl.adt.StackADT;
import utilitiesImpl.queues.CircularArrayQueue;

import java.util.Iterator;

/**
 * Implementation of an automated navigation strategy for Bot players.
 */
public class BotNavigator implements IPlayerNavigator {

    private static final int MEMORY_LIMIT = 5;

    private final QueueADT<IRoom> visited = new CircularArrayQueue<>(MEMORY_LIMIT);

    /**
     * Decides the next room to visit based on a priority system.
     *
     * @param player    The bot entity.
     * @param neighbors An iterator of available adjacent rooms.
     * @return The chosen {@link IRoom} destination.
     * @throws EmptyCollectionException If internal queue operations fail.
     */
    @Override
    public IRoom chooseNextRoom(Player player, Iterator<IRoom> neighbors) throws EmptyCollectionException {

        IRoom current = player.getCurrentRoom();
        this.isVisited(current);

        IRoom fallback = null;

        while (neighbors.hasNext()) {
            IRoom next = neighbors.next();

            if (next.getType() == RoomType.TREASURE) {
                return next;
            }

            if (!hasVisited(next)) {
                return next;
            }

            if (fallback == null && !next.equals(current)) {
                fallback = next;
            }
        }

        if (fallback != null) {
            return fallback;
        }

        return this.getPrevious(player);
    }

    /**
     * Executes the movement logic for the bot.
     *
     * @param player The bot player.
     * @param nextRoom The target room.
     * @throws EmptyCollectionException If stack operations fail.
     */
    @Override
    public void move(Player player, IRoom nextRoom) throws EmptyCollectionException {
        if (nextRoom == null) {
            return;
        }

        IRoom previous = this.getPrevious(player);

        if (nextRoom.equals(previous)) {
            player.getPathHistory().pop();
            player.forcePosition(previous);
        } else {
            player.moveTo(nextRoom);
        }
    }

    /**
     * Move the bot to retreat to the previous room.
     *
     * @param player The bot player.
     * @throws EmptyCollectionException If the history stack is empty.
     */
    @Override
    public void goBack(Player player) throws EmptyCollectionException {
        IRoom previous = this.getPrevious(player);

        if (previous != null) {
            player.getPathHistory().pop();
            player.forcePosition(previous);
        }
    }

    /**
     * Remember the rooms the bot pass trough, wtih a limited memory of %.
     *
     * @param currentRoom The room to remember.
     * @throws EmptyCollectionException If queue operations fail.
     */
    private void isVisited(IRoom currentRoom) throws EmptyCollectionException {
        int size = visited.size();
        boolean found = false;

        for (int i = 0; i < size; i++) {
            IRoom room = visited.dequeue();

            if (room.equals(currentRoom)) {
                found = true;
            } else {
                visited.enqueue(room);
            }
        }

        if (!found && visited.size() == MEMORY_LIMIT) {
            visited.dequeue();
        }

        visited.enqueue(currentRoom);
    }

    /**
     * See if the roomhas already been visited by the bot.
     *
     * @param room The {@link IRoom} to remember.
     * @throws EmptyCollectionException If queue operations fail.
     */
    private boolean hasVisited(IRoom room) throws EmptyCollectionException {
        boolean found = false;

        for (int i = 0; i < visited.size(); i++) {
            IRoom tmp = visited.dequeue();

            if (tmp.equals(room)) {
                found = true;
            }

            visited.enqueue(tmp);
        }

        return found;
    }

    /**
     * Get the previous room from the bot history.
     *
     * @param player the bot player.
     * @throws EmptyCollectionException If stack operations fail.
     */
    private IRoom getPrevious(Player player) throws EmptyCollectionException {
        StackADT<IRoom> stack = player.getPathHistory();

        if (stack.size() < 2) {
            return null;
        }

        IRoom current = stack.pop();
        IRoom previous = stack.peek();
        stack.push(current);

        return previous;
    }
}