package rpg.battle;

import java.util.Scanner;
import java.util.function.Consumer;
import rpg.model.ActionResult;
import rpg.model.Boss;
import rpg.model.Enemy;
import rpg.model.Player;
import rpg.story.BattleRunner;

/**
 * Mengatur loop pertarungan turn-based antara Player dan Enemy/Boss.
 */
public class Battle implements BattleRunner {
    private final Scanner in;
    private final BattleLog log;

    public Battle(Scanner in) {
        this(in, new BattleLog());
    }

    public Battle(Scanner in, BattleLog log) {
        this.in = in;
        this.log = log;
    }

    @Override
    public boolean fight(Player player, Enemy enemy, Consumer<String> onBossPhaseChange) {
        int round = 1;

        try {
            while (player.isAlive() && enemy.isAlive()) {
                log.printStatus(player, enemy, round);

                if (!executePlayerTurn(player, enemy)) {
                    return false;
                }
                if (!enemy.isAlive()) {
                    if (tryNextBossPhase(enemy, onBossPhaseChange)) {
                        round++;
                        continue;
                    }
                    return true;
                }

                log.printResult(enemy.act(player));
                if (!player.isAlive()) {
                    return false;
                }

                log.printResult(player.endRound());
                if (!player.isAlive()) {
                    return false;
                }

                log.printResult(enemy.endRound());
                if (!enemy.isAlive()) {
                    if (tryNextBossPhase(enemy, onBossPhaseChange)) {
                        round++;
                        continue;
                    }
                    return true;
                }

                round++;
            }

            return player.isAlive();
        } finally {
            player.resetSkill();
        }
    }

    private boolean executePlayerTurn(Player player, Enemy enemy) {
        while (true) {
            log.printMenu(player);
            if (!in.hasNextLine()) {
                return false;
            }
            String input = in.nextLine().trim();

            switch (input) {
                case "1" -> {
                    log.printResult(player.attack(enemy));
                    return true;
                }
                case "2" -> {
                    ActionResult res = player.useSkill();
                    log.printResult(res);
                    if (!"SKILL_COOLDOWN".equals(res.type())) {
                        return true;
                    }
                }
                case "3" -> {
                    log.printResult(player.dodge());
                    return true;
                }
                default -> System.out.println("Pilihan tidak valid, masukkan 1, 2, atau 3.");
            }
        }
    }

    private boolean tryNextBossPhase(Enemy enemy, Consumer<String> onBossPhaseChange) {
        if (enemy instanceof Boss boss && boss.hasNextPhase()) {
            ActionResult phaseRes = boss.transitionToNextPhase();
            log.printResult(phaseRes);
            if (onBossPhaseChange != null) {
                onBossPhaseChange.accept(boss.getName());
            }
            return true;
        }
        return false;
    }
}
