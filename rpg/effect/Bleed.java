package rpg.effect;

import rpg.model.Character;

public class Bleed extends StatusEffect {
    private final int damagePerTurn;

    public Bleed(int sourceAtk) {
        this(sourceAtk, 2);
    }

    public Bleed(int sourceAtk, int duration) {
        super("Bleed", duration);
        this.damagePerTurn = (int) Math.round(sourceAtk * 0.20);
    }

    @Override
    public void onTurnEnd(Character target) {
        target.takeTrueDamage(damagePerTurn);
    }
}