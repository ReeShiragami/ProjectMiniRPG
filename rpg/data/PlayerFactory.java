package rpg.data;

import rpg.model.Player;

public final class PlayerFactory {
    private PlayerFactory() { }

    public static Player jack() {
        return new Player("Jack", 150, 75, 50);
    }
}