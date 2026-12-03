package rpg.battle;

import java.util.List;
import java.util.stream.Collectors;
import rpg.effect.StatusEffect;
import rpg.model.ActionResult;
import rpg.model.Character;
import rpg.model.Enemy;
import rpg.model.Player;

/**
 * Menampilkan status pertarungan, menu aksi, dan narasi hasil ActionResult ke
 * konsol.
 */
public class BattleLog {

    public void printStatus(Player player, Enemy enemy, int round) {
        System.out.println();
        System.out.println("=== Ronde " + round + " ===");
        System.out.println(formatCharacter(player));
        System.out.println(formatCharacter(enemy));
    }

    public void printMenu(Player player) {
        String skillStatus = player.isSkillReady()
                ? "Siap"
                : "Cooldown " + player.getSkillCooldown() + " turn";
        System.out.println("Pilih aksi: ");
        System.out.println(" [1. Basic Attack]\t [2. Skill: Saya Akan Lawan! (" + skillStatus + ")] \t[3. Dodge]");
        System.out.print("Pilihan (1-3): ");
    }

    public void printResult(ActionResult r) {
        if (r == null)
            return;

        switch (r.type()) {
            case "ATTACK" -> {
                System.out.println(r.actorName() + " menyerang " + r.targetName()
                        + " sebesar " + r.damage() + " damage!");
                if (r.appliedEffect() != null) {
                    System.out.println("Gawat! " + r.targetName()
                            + " terkena efek " + r.appliedEffect() + "!");
                }
            }
            case "SKILL" -> System.out.println(r.actorName()
                    + " mengaktifkan \"Saya Akan Lawan!\" (ATK x2 selama 3 turn)!");
            case "SKILL_COOLDOWN" -> System.out.println(r.actorName()
                    + " gagal memakai skill karena masih cooldown!");
            case "DODGE_READY" -> System.out.println(r.actorName()
                    + " bersiap menghindar (Dodge)!");
            case "DODGED" -> {
                System.out.println(r.targetName()
                        + " berhasil menghindari serangan " + r.actorName() + "!");
                if (r.heal() > 0) {
                    System.out.println(">> " + r.targetName()
                            + " memulihkan " + r.heal() + " HP!");
                }
            }
            case "REGEN" -> System.out.println(r.actorName()
                    + " merapal sihir dan mengaktifkan efek Regen!");
            case "END_ROUND" -> {
                if (r.damage() > 0) {
                    System.out.println(r.actorName() + " menerima "
                            + r.damage() + " damage dari efek status!");
                }
                if (r.heal() > 0) {
                    System.out.println(r.actorName() + " memulihkan "
                            + r.heal() + " HP di akhir ronde!");
                }
            }
            case "BOSS_PHASE" -> System.out.println(r.actorName()
                    + " bangkit ke fase baru dengan " + r.heal() + " HP!");
            default -> {
            }
        }
    }

    private String formatCharacter(Character c) {
        String base = String.format("%s | HP: %d/%d | ATK: %d | DEF: %d",
                c.getName(), c.getHp(), c.getMaxHp(), c.getEffectiveAtk(), c.getDef());
        List<StatusEffect> effects = c.getEffects();
        if (effects.isEmpty()) {
            return base;
        }
        String effectList = effects.stream()
                .map(e -> e.getName() + "(" + e.getDuration() + ")")
                .collect(Collectors.joining(", "));
        return base + " | Efek: [" + effectList + "]";
    }
}
