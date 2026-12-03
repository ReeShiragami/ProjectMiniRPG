package rpg;

import java.util.List;
import java.util.Scanner;
import rpg.battle.Battle;
import rpg.data.PlayerFactory;
import rpg.data.StoryFactory;
import rpg.model.Player;
import rpg.story.BattleRunner;
import rpg.story.ConsoleStoryView;
import rpg.story.Scene;
import rpg.story.StoryView;

/**
 * Titik masuk utama untuk menjalankan game Mini RPG.
 */
public class Main {
    public static void main(String[] args) {
        try (Scanner in = new Scanner(System.in)) {
            StoryView view = new ConsoleStoryView(in);
            BattleRunner battle = new Battle(in);
            Player player = PlayerFactory.jack();

            List<Scene> scenes = StoryFactory.build(battle, view);
            for (Scene scene : scenes) {
                if (scene.play(player) == Scene.Result.GAME_OVER) {
                    break;
                }
            }
        }
    }
}
