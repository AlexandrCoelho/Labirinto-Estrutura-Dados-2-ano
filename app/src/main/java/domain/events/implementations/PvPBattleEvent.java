package domain.events.implementations;

import customexceptions.EmptyCollectionException;
import domain.character.Player;
import domain.creature.Creature;
import domain.events.Event;
import domain.events.EventType;
import domain.events.implementations.strategy.IMultiEventStrategy;
import engine.PlayerQueue;

import java.util.Iterator;

/**
 * Represents a PvP battle event between players.
 */
public class PvPBattleEvent extends Event implements IMultiEventStrategy {

    public PvPBattleEvent() {
        super(EventType.PVP_BATTLE);
    }

    @Override
    public void executeEvent(Player player, PlayerQueue queue) throws EmptyCollectionException {
        if (queue.size() <= 1) {
            player.logEvent("No other players to battle...");
            return;
        }

        // Find an opponent (similar to swap, pick random or next)
        // For simplicity, let's pick a random opponent that is NOT the current player
        // Note: PlayerQueue doesn't have "getRandomOpponent" exposed easily besides playerRandomSwap
        // But we can iterate.
        
        Player opponent = null;
        Iterator<Player> it = queue.getAllPlayers();
        while(it.hasNext()){
             Player p = it.next();
             if(!p.equals(player)){
                 opponent = p;
                 break; // Just pick the first available for now
             }
        }

        if (opponent == null) return;

        player.logEvent("Battling against " + opponent.getName() + "!");
        opponent.logEvent("Challenged by " + player.getName() + "!");

        // Simple Battle Logic
        // Compare first creature of each team
        Creature p1Creature = getFirstCreature(player);
        Creature p2Creature = getFirstCreature(opponent);

        if (p1Creature != null && p2Creature != null) {
            // Battle logic: Higher attack wins?
            if (p1Creature.getAttackPower() > p2Creature.getAttackPower()) {
                player.logEvent("You WON the battle against " + opponent.getName());
                opponent.logEvent("You LOST the battle against " + player.getName());
                // Reward?
                player.addExtraTurns(1);
            } else if (p2Creature.getAttackPower() > p1Creature.getAttackPower()) {
                opponent.logEvent("You WON the battle against " + player.getName());
                player.logEvent("You LOST the battle against " + opponent.getName());
                opponent.addExtraTurns(1);
            } else {
                player.logEvent("It's a DRAW!");
                opponent.logEvent("It's a DRAW!");
            }
        } else {
            player.logEvent("One of the players has no creatures! Battle canceled.");
        }
    }

    private Creature getFirstCreature(Player p) {
        Iterator<Creature> it = p.getTeam();
        if (it != null && it.hasNext()) {
            return it.next();
        }
        return null;
    }
}
