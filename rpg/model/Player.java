package rpg.model;

import rpg.effect.AtkBuff;

public class Player extends Character {
    private boolean isDodging = false;
    private double dodgeHealPercent = 0.0;
    private int skillCooldown = 0;

    public Player(String name, int maxHp, int atk, int def) {
        super(name, maxHp, atk, def);
    }

    public ActionResult dodge() {
        this.isDodging = true;
        return new ActionResult("DODGE_READY", this.name, null, 0, 0, null);
    }

    public ActionResult useSkill() {
        if (skillCooldown > 0) {
            return new ActionResult("SKILL_COOLDOWN", this.name, null, 0, 0, null);
        }
        this.addEffect(new AtkBuff());
        this.skillCooldown = 5;
        return new ActionResult("SKILL", this.name, this.name, 0, 0, "AtkBuff");
    }

    @Override
    public int takeDamage(int incomingAtk) {
        if (this.isDodging) {
            this.isDodging = false;
            if (Math.random() < 0.90) {
                if (dodgeHealPercent > 0) {
                    heal((int) Math.round(this.maxHp * dodgeHealPercent));
                }
                return -1;
            }
        }
        return super.takeDamage(incomingAtk);
    }

    @Override
    public ActionResult endRound() {
        if (skillCooldown > 0) {
            skillCooldown--;
        }
        return super.endRound();
    }

    // method modifier untuk class Item
    public void multiplyAtk(double multiplier) {
        this.atk = (int) Math.round(this.atk * multiplier);
    }

    public void multiplyDef(double multiplier) {
        this.def = (int) Math.round(this.def * multiplier);
    }

    public void setDodgeHealPercent(double percent) {
        this.dodgeHealPercent = percent;
    }

    public boolean isSkillReady() {
        return skillCooldown == 0;
    }

    public int getSkillCooldown() {
        return skillCooldown;
    }
}