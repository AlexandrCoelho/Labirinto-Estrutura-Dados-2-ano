package domain.character;

import domain.graph.IRoom;
import engine.navigation.IPlayerNavigator;
import reports.LogsPlayer;
import domain.character.playerstrategies.IEnigmaStrategy;
import utilitiesImpl.adt.StackADT;
import utilitiesImpl.adt.listas.UnorderedListADT;
import utilitiesImpl.arraylists.ArrayUnorderedList;
import utilitiesImpl.stack.ArrayStack;
import domain.creature.Creature;

import java.util.Iterator;

/**
 * Represents a player entity within the game.
 */
public class Player {
    private static int counter = 1;
    private final int id;

    private final String name;
    private final IEnigmaStrategy playerStrategy;
    private final IPlayerNavigator navigator;

    private IRoom currentRoom;

    private final StackADT<IRoom> pathHistory;
    private final UnorderedListADT<IRoom> fullHistory;

    private final UnorderedListADT<LogsPlayer> personalLogs;
    private final UnorderedListADT<Creature> team;

    private int blockedTurns;
    private int extraTurn;

    /**
     * Constructs a new Player instance.
     *
     * @param name           the name of the player.
     * @param startRoom      the initial {@link IRoom} where the player starts.
     * @param playerStrategy the strategy used to solve enigmas.
     * @param navigator      the navigation logic (manual or automatic) used by the player.
     */
    Player(String name, IRoom startRoom, IEnigmaStrategy playerStrategy, IPlayerNavigator navigator) {
        this.id = counter++;
        this.name = name;

        this.playerStrategy = playerStrategy;
        this.navigator = navigator;

        this.blockedTurns = 0;
        this.extraTurn = 0;

        this.currentRoom = startRoom;
        this.personalLogs = new ArrayUnorderedList<>();
        this.team = new ArrayUnorderedList<>();

        this.pathHistory = new ArrayStack<>();
        this.pathHistory.push(startRoom);

        this.fullHistory = new ArrayUnorderedList<>();
        this.fullHistory.addToRear(startRoom);
    }

    /**
     * Retrieves the player's name.
     *
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * Retrieves the navigator assigned to this player.
     *
     * @return IPlayerNavigator instance.
     */
    public IPlayerNavigator getNavigator() {
        return navigator;
    }

    /**
     * Retrieves the strategy used for solving enigmas.
     *
     * @return the IEnigmaStrategy instance.
     */
    public IEnigmaStrategy getPlayerStrategy() {
        return playerStrategy;
    }

    /**
     * Gets the room the player is currently located in.
     *
     * @return the current IRoom.
     */
    public IRoom getCurrentRoom() {
        return this.currentRoom;
    }

    /**
     * Moves the player to a new room.
     *
     * @param nextRoom the target to move into.
     */
    public void moveTo(IRoom nextRoom) {
        this.currentRoom = nextRoom;

        this.pathHistory.push(nextRoom);
        this.fullHistory.addToRear(nextRoom);
    }

    /**
     * Forces the player's position to a specific room without strictly "moving" there.
     *
     * @param room the place the player goes.
     */
    public void forcePosition(IRoom room) {
        this.currentRoom = room;

        this.fullHistory.addToRear(room);
    }


    /**
     * Retrieves the complete history of visited rooms.
     *
     * @return an Iterable of all rooms visited since instantiation.
     */
    public Iterable<IRoom> getFullHistory() {
        return fullHistory;
    }

    /**
     * Adds a creature to the player's team.
     * @param creature The creature to add.
     */
    public void addCreature(Creature creature) {
        this.team.addToRear(creature);
    }

    /**
     * Gets the player's team of creatures.
     * @return Iterator of creatures.
     */
    public Iterator<Creature> getTeam() {
        return team.iterator();
    }

    /**
     * Retrieves the first creature in the team (The active fighter).
     * @return The lead Creature or null if team is empty.
     */
    public Creature getLeadCreature() {
        Iterator<Creature> it = team.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    /**
     * Applies damage to the player's active creature.
     * @param amount The damage value.
     */
    public void takeDamage(int amount) {
        Creature c = getLeadCreature();
        if (c != null && !c.isFainted()) {
            c.takeDamage(amount);
            logEvent("TOOK_DAMAGE_" + amount);
        }
    }

    /**
     * Checks if the player is currently allowed to move.
     *
     * @return true if the player has no blocked turns remaining;  false otherwise.
     */
    public boolean canMove() {
        return blockedTurns <= 0;
    }


    /**
     * Adds a penalty that prevents movement for a specific number of turns.
     *
     * @param amount the number of turns to block.
     */
    public void addBlockedTurns(int amount) {
        this.blockedTurns += amount;
    }

    /**
     * Reduces the remaining blocked turns counter by one.
     */
    public void decrementBlockedTurns() {
        if (blockedTurns > 0) {
            blockedTurns--;
        }
    }

    /**
     * Gets the number of turns the player is currently blocked for.
     *
     * @return tblockedTurns
     */
    public int getBlockedTurns() {
        return blockedTurns;
    }

    /**
     * Checks if the player has an extra turn available.
     *
     * @return true if an extra turn is banked; @code false otherwise
     */
    public int getExtraTurns() {
        return extraTurn;
    }

    /**
     * Grants the player an additional turn
     */
    public void addExtraTurns(int turns) {
        this.extraTurn = turns;
    }

    /**
     * Consumes the available extra turn.
     */
    public void consumeExtraTurn() {
        this.extraTurn--;
    }

    /**
     * Adds a generic log entry to the player's personal logs.
     *
     * @param log the {@link LogsPlayer} object to add.
     */
    public void addLog(LogsPlayer log) {
        this.personalLogs.addToRear(log);
    }

    /**
     * Logs a movement event.
     *
     * @param from the room moving from.
     */
    public void logMove(IRoom from, IRoom to) {
        this.addLog(new LogsPlayer("MOVE", from.getId(), to.getId(), true));
    }


    /**
     * Logs a general gameplay event occurring in the current room.
     *
     * @param eventName the description of the event.
     */
    public void logEvent(String eventName) {
        this.addLog(new LogsPlayer("EVENT", currentRoom.getId(), eventName, true));
    }

    /**
     * Logs the outcome of an attempt to solve an enigma.
     *
     * @param success  true if the enigma was solved correctly.
     * @param enigmaId the identifier of the enigma.
     */
    public void logEnigma(boolean success, String enigmaId) {
        this.addLog(new LogsPlayer("ENIGMA", currentRoom.getId(), enigmaId, success));
    }

    /**
     * Logs an interaction with a lever.
     *
     * @param success true if the lever was successfully operated.
     * @param roomId  the ID of the room where the lever is located.
     */
    public void logLever(boolean success, String roomId) {
        this.addLog(new LogsPlayer("LEVER", roomId, "Lever Pulled", success));
    }

    /**
     * Retrieves the collection of personal logs.
     *
     * @return an Iterable of {@link LogsPlayer}.
     */
    public Iterator<LogsPlayer> getPersonalLogs() {
        return personalLogs.iterator();
    }

    /**
     * Retrieves the active path history stack.
     *
     * @return pathHistory a instance of StackADT containing the path of rooms.
     */
    public StackADT<IRoom> getPathHistory() {
        return pathHistory;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }

        if (!(object instanceof Player)) {
            return false;
        }

        Player other = (Player) object;

        return this.id == other.id;
    }

    @Override
    public String toString() {
        return "Player{" +
                "id =" + id + '\'' +
                ",Name =" + name +
                '}';
    }
}