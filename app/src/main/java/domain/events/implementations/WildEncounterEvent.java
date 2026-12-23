package domain.events.implementations;

import domain.character.Player;
import domain.creature.Creature;
import domain.events.Event;
import domain.events.EventType;
import domain.events.implementations.strategy.ISingleEventStrategy;

import java.util.Random;

/**
 * Represents a wild creature encounter event.
 */
public class WildEncounterEvent extends Event implements ISingleEventStrategy {

    public WildEncounterEvent() {
        super(EventType.WILD_ENCOUNTER);
    }

    @Override
    public void executeEvent(Player player) {
        Random rand = new Random();
        // Generate a random creature
        String[] names = {"GlitchBit", "JavaBug", "NullPointer", "SegFault"};
        String name = names[rand.nextInt(names.length)];
        int hp = 20 + rand.nextInt(30); // 20-50 HP
        int atk = 5 + rand.nextInt(10); // 5-15 ATK

        Creature wildCreature = new Creature(name, hp, atk);
        
        player.logEvent("Encountered wild " + wildCreature.getName() + "!");

        // Simple capture mechanic for now
        // In a real game, we would enter a battle phase loop.
        // Here we simulate a quick auto-battle or auto-catch.
        
        player.addCreature(wildCreature);
        player.logEvent("Caught " + wildCreature.getName() + "!");
    }
}
