package rpg.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import rpg.battle.DamageFormula;
import rpg.battle.PercentageReduction;
import rpg.effect.AtkBuff;
import rpg.effect.StatusEffect;

public abstract class Character {
    protected String name;
    protected int maxHp;
    protected int hp;
    protected int atk;
    protected int def;
    protected final List<StatusEffect> effects = new ArrayList<>();
    protected final DamageFormula formula = new PercentageReduction();

    public Character(String name, int maxHp, int atk, int def) {
        this.name = name;
        this.maxHp = maxHp;
        this.hp = maxHp;
        this.atk = atk;
        this.def = def;
    }

    public ActionResult attack(Character target) {
        int hpBefore = target.getHp();
        int dmg = target.takeDamage(this.getEffectiveAtk());
        if (dmg == -1) {
            int healAmount = Math.max(0, target.getHp() - hpBefore);
            return new ActionResult("DODGED", this.name, target.getName(), 0, healAmount, null);
        }
        return new ActionResult("ATTACK", this.name, target.getName(), dmg, 0, null);
    }

    public int takeDamage(int incomingAtk) {
        int finalDamage = formula.calculate(incomingAtk, this.def);
        this.hp = Math.max(0, this.hp - finalDamage);
        return finalDamage;
    }

    public int takeTrueDamage(int amount) {
        int actualDamage = Math.max(0, amount);
        this.hp = Math.max(0, this.hp - actualDamage);
        return actualDamage;
    }

    public int heal(int amount) {
        int before = this.hp;
        this.hp = Math.min(this.maxHp, this.hp + amount);
        return this.hp - before;
    }

    public void healFull() {
        this.hp = this.maxHp;
    }

    public void addEffect(StatusEffect newEffect) {
        for (StatusEffect existing : effects) {
            if (existing.getClass().equals(newEffect.getClass())) {
                existing.refreshDuration(newEffect.getDuration());
                return;
            }
        }
        effects.add(newEffect);
    }

    public ActionResult endRound() {
        int hpBefore = this.hp;
        Iterator<StatusEffect> it = effects.iterator();
        while (it.hasNext()) {
            StatusEffect effect = it.next();
            effect.onTurnEnd(this);
            effect.decrementDuration();
            if (effect.isExpired()) {
                it.remove();
            }
        }

        int diff = this.hp - hpBefore;
        int dmg = diff < 0 ? Math.abs(diff) : 0;
        int heal = diff > 0 ? diff : 0;
        return new ActionResult("END_ROUND", this.name, null, dmg, heal, null);
    }

    public int getEffectiveAtk() {
        double multiplier = 1.0;
        for (StatusEffect effect : effects) {
            if (effect instanceof AtkBuff buff) {
                multiplier *= buff.getMultiplier();
            }
        }
        return (int) Math.round(this.atk * multiplier);
    }

    public boolean isAlive() { return this.hp > 0; }
    public String getName() { return name; }
    public int getMaxHp() { return maxHp; }
    public int getHp() { return hp; }
    public int getAtk() { return atk; }
    public int getDef() { return def; }
    public List<StatusEffect> getEffects() { return List.copyOf(effects); }
}