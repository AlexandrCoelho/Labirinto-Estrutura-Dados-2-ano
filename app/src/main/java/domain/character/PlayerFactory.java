package domain.character;

import domain.character.playerstrategies.BotEnigmaStrategy;
import domain.character.playerstrategies.HumanEnigmaStrategy;
import domain.graph.IRoom;
import engine.navigation.BotNavigator;
import engine.navigation.HumanNavigator;
import dataio.importer.IDataHuman;
import domain.creature.Creature; // Added

/**
 * Factory class responsible for instantiating different types of {@link Player} entities.
 */
public class PlayerFactory {

    /**
     * Creates a new Player instance configured for human control.
     *
     * @param name     The name of the player.
     * @param start    The initial {@link IRoom} where the player starts.
     * @param importer The {@link IDataHuman} interface used to handle user interactions/input.
     * @return A fully initialized {@link Player} object configured for a human user.
     */
    public Player createHuman(String name, IRoom start, IDataHuman importer) {
        Player p = new Player(name, start, new HumanEnigmaStrategy(importer), new HumanNavigator(importer));
        p.addCreature(new Creature("Pikachu", 100, 20));
        return p;
    }

    /**
     * Creates a new Player instance configured as  Bot.
     *
     * @param name  The name of the bot.
     * @param start The initial {@link IRoom} where the bot starts.
     * @return A fully initialized {@link Player} object configured with AI strategies.
     */
    public Player createBot(String name, IRoom start) {
        Player p = new Player(name, start, new BotEnigmaStrategy(), new BotNavigator());
        p.addCreature(new Creature("Meowth", 80, 15));
        return p;
    }
}