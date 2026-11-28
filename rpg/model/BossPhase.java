package rpg.model;

public class BossPhase {
    private final String phaseName;
    private final int maxHp;
    private final int atk;
    private final int def;
    private final double burnChance;
    private final int burnDuration;

    public BossPhase(String phaseName, int maxHp, int atk, int def, double burnChance, int burnDuration) {
        this.phaseName = phaseName;
        this.maxHp = maxHp;
        this.atk = atk;
        this.def = def;
        this.burnChance = burnChance;
        this.burnDuration = burnDuration;
    }

    public String getPhaseName() { return phaseName; }
    public int getMaxHp() { return maxHp; }
    public int getAtk() { return atk; }
    public int getDef() { return def; }
    public double getBurnChance() { return burnChance; }
    public int getBurnDuration() { return burnDuration; }
}