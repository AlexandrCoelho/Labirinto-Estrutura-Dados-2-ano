package domain.graph.resolutions;

import customexceptions.EmptyCollectionException;
import domain.character.Player;

public class NormalResolution implements IRoomResolution {

    @Override
    public boolean resolve(Player player) throws EmptyCollectionException {
        return false;
    }

    @Override
    public boolean canAdvance() {
        return true;
    }
}
