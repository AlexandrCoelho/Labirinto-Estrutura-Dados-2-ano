package ui.consola;

import customexceptions.EmptyCollectionException;
import domain.character.Player;
import domain.graph.IRoom;
import utilitiesImpl.adt.StackADT;
import utilitiesImpl.stack.ArrayStack;

/**
 * Implementation of player action tracking
 */
public class PlayerActionTracker implements IPlayerActionTracker {

    @Override
    public void onTurnStart(Player player) {
        System.out.println("\nTurn: " + player.toString() + " <-> AT: " + player.getCurrentRoom().toString());
    }

    @Override
    public void onPlayerBlocked(Player player) {
        System.out.println(player.getName() + "You need to Recover first!!.You have : [" + player.getBlockedTurns() + "]Blocked turns ");
    }

    @Override
    public void onNoNeighbors(Player player) {
        System.out.println(player.getName() + " This room is BLOCKED!");
    }

    @Override
    public void onMove(Player player, IRoom from, IRoom to) {
        System.out.println(" -> Move: " + from.getType().toString() + " <-> TO <-> " + to.getType() + " [" + to.getType().toString() + "]");
    }

    @Override
    public void onLeverPulled(Player player, String roomId) {
        System.out.println(" Lever PULLED!: " + player.getName() + " Watch OUT!!!! " + roomId);
    }

    @Override
    public void brokenFeet() {
        System.out.println("you broke your feet, you´ll be fine!");
    }

    @Override
    public void newShoes() {
        System.out.println("You just got brand new shoes!!");
    }

    public void printPathHistory(StackADT<IRoom> history) throws EmptyCollectionException {
        System.out.println("==== The Winner PATH ====\n");

        StackADT<IRoom> tmp = new ArrayStack<>();
        StackADT<IRoom> copy = new ArrayStack<>();

        while (!history.isEmpty()) {
            IRoom room = history.pop();
            tmp.push(room);
        }

        while (!tmp.isEmpty()) {
            IRoom room = tmp.pop();

            history.push(room);
            copy.push(room);
        }

        while (!copy.isEmpty()) {
            IRoom room = copy.pop();
            System.out.println(room.getId() + " - " + room.getType().toString());
        }

        System.out.println("=============================\n");
    }

}
