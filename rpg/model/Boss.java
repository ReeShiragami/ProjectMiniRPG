package rpg.model;

import java.util.List;

public class Boss extends Enemy {
    private final List<BossPhase> phases;
    private int currentPhaseIndex = 0;

    public Boss(List<BossPhase> phases) {
        super(
            phases.get(0).getPhaseName(),
            phases.get(0).getMaxHp(),
            phases.get(0).getAtk(),
            phases.get(0).getDef(),
            0.0, 0.0,
            phases.get(0).getBurnChance(),
            phases.get(0).getBurnDuration()
        );
        this.phases = phases;
    }

    public boolean hasNextPhase() {
        return currentPhaseIndex + 1 < phases.size();
    }

    public ActionResult transitionToNextPhase() {
        if (!hasNextPhase()) return null;

        currentPhaseIndex++;
        BossPhase next = phases.get(currentPhaseIndex);
        this.name = next.getPhaseName();
        this.maxHp = next.getMaxHp();
        this.hp = next.getMaxHp();
        this.atk = next.getAtk();
        this.def = next.getDef();
        this.burnChance = next.getBurnChance();
        this.burnDuration = next.getBurnDuration();
        this.effects.clear();

        return new ActionResult("BOSS_PHASE", this.name, null, 0, this.maxHp, null);
    }
}