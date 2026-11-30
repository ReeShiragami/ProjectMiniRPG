package rpg.story;

import java.util.List;
import java.util.function.Supplier;

import rpg.model.Enemy;
import rpg.model.Player;

public class BattleScene implements Scene {

    private final Supplier<Enemy> enemyFactory;   // musuh baru tiap percobaan
    private final List<String> introLines;
    private final List<String> victoryLines;
    private final List<String> phaseChangeLines;  // dialog saat Boss pindah fase (kosong untuk musuh biasa)
    private final BattleRunner battle;
    private final StoryView view;

    public BattleScene(Supplier<Enemy> enemyFactory, List<String> introLines, List<String> victoryLines,
                       List<String> phaseChangeLines, BattleRunner battle, StoryView view) {
        this.enemyFactory = enemyFactory;
        this.introLines = introLines;
        this.victoryLines = victoryLines;
        this.phaseChangeLines = phaseChangeLines;
        this.battle = battle;
        this.view = view;
    }

    public BattleScene(Supplier<Enemy> enemyFactory, List<String> introLines, List<String> victoryLines,
                       BattleRunner battle, StoryView view) {
        this(enemyFactory, introLines, victoryLines, List.of(), battle, view);
    }

    @Override
    public Result play(Player player) {
        if (!introLines.isEmpty()) view.show(introLines);

        player.healFull();

        boolean won = battle.fight(player, enemyFactory.get(),
                newPhaseName -> { if (!phaseChangeLines.isEmpty()) view.show(phaseChangeLines); });

        if (!won) {
            view.gameOver();
            return Result.GAME_OVER;
        }
        if (!victoryLines.isEmpty()) view.show(victoryLines);
        return Result.CONTINUE;
    }
}