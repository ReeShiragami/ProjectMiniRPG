package rpg.story;

import java.util.function.Consumer;

import rpg.model.Enemy;
import rpg.model.Player;


public interface BattleRunner {
    boolean fight(Player player, Enemy enemy, Consumer<String> onBossPhaseChange);
}