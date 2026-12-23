package ui.consola;

import customexceptions.EmptyCollectionException;
import domain.character.Player;
import domain.graph.IRoom;
import domain.events.IEvent;
import utilitiesImpl.adt.StackADT;

/**
 * Composite implementation of IGameTracker that delegates to specialized trackers.
 * This class follows the Interface Segregation Principle by composing smaller,
 * focused tracker implementations.
 */
public class GameTracker implements IGameTracker {

    private final IGameLifecycleTracker lifecycleTracker;
    private final IPlayerActionTracker playerActionTracker;
    private final IEnigmaTracker enigmaTracker;
    private final IEventTracker eventTracker;

    /**
     * Creates a GameTracker with default implementations
     */
    public GameTracker() {
        this.lifecycleTracker = new GameLifecycleTracker();
        this.playerActionTracker = new PlayerActionTracker();
        this.enigmaTracker = new EnigmaTracker();
        this.eventTracker = new EventTracker();
    }


    @Override
    public void brokenFeet() {
        playerActionTracker.brokenFeet();
    }

    @Override
    public void newShoes() {
        System.out.println("You just got brand new shoes!!");
    }

    @Override
    public void onGameStart() {
        lifecycleTracker.onGameStart();
    }

    @Override
    public void onTurnStart(Player player) {
        playerActionTracker.onTurnStart(player);
    }

    @Override
    public void onPlayerBlocked(Player player) {
        playerActionTracker.onPlayerBlocked(player);
    }

    @Override
    public void onNoNeighbors(Player player) {
        playerActionTracker.onNoNeighbors(player);
    }

    @Override
    public void onMove(Player player, IRoom from, IRoom to) {
        playerActionTracker.onMove(player, from, to);
    }

    @Override
    public void printEnigmaQuestion(String question) {
        enigmaTracker.printEnigmaQuestion(question);
    }

    @Override
    public void onEnigmaSolved(Player player, String enigmaId) {
        enigmaTracker.onEnigmaSolved(player, enigmaId);
    }

    @Override
    public void onEnigmaFailed(Player player, String enigmaId) {
        enigmaTracker.onEnigmaFailed(player, enigmaId);
    }

    @Override
    public void onLeverPulled(Player player, String roomId) {
        playerActionTracker.onLeverPulled(player, roomId);
    }

    @Override
    public void onEventApplied(Player player, IEvent event) {
        eventTracker.onEventApplied(player, event);
    }

    @Override
    public void onEventNoApplied(Player player) {
        eventTracker.onEventNoApplied(player);
    }

    @Override
    public void onVictory(Player winner) {
        lifecycleTracker.onVictory(winner);
    }

    @Override
    public void onTimeout(Player winner) {
        lifecycleTracker.onTimeout(winner);
    }

    @Override
    public void printPathHistory(StackADT<IRoom> rooms) throws EmptyCollectionException {
        playerActionTracker.printPathHistory(rooms);
    }

}