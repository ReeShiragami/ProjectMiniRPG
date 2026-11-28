package rpg.model;

import rpg.effect.Bleed;
import rpg.effect.Burn;
import rpg.effect.Regen;

public class Enemy extends Character {
    protected double regenChance;
    protected double bleedChance;
    protected double burnChance;
    protected int burnDuration;

    public Enemy(String name, int maxHp, int atk, int def, double regenChance, double bleedChance, double burnChance, int burnDuration) {
        super(name, maxHp, atk, def);
        this.regenChance = regenChance;
        this.bleedChance = bleedChance;
        this.burnChance = burnChance;
        this.burnDuration = burnDuration;
    }

    public ActionResult act(Player target) {
        if (regenChance > 0 && Math.random() < regenChance) {
            this.addEffect(new Regen());
            return new ActionResult("REGEN", this.name, this.name, 0, 0, "Regen");
        }

        int hpBefore = target.getHp();
        int dmg = target.takeDamage(this.getEffectiveAtk());
        if (dmg == -1) {
            int healAmount = Math.max(0, target.getHp() - hpBefore);
            return new ActionResult("DODGED", this.name, target.getName(), 0, healAmount, null);
        }

        String appliedEffect = null;
        if (bleedChance > 0 && Math.random() < bleedChance) {
            target.addEffect(new Bleed(this.getEffectiveAtk()));
            appliedEffect = "Bleed";
        } else if (burnChance > 0 && Math.random() < burnChance) {
            target.addEffect(new Burn(this.getEffectiveAtk(), burnDuration));
            appliedEffect = "Burn";
        }

        return new ActionResult("ATTACK", this.name, target.getName(), dmg, 0, appliedEffect);
    }
}