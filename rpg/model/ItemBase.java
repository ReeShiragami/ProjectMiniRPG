package rpg.model;

/**
 * Kelas dasar untuk semua item yang dapat diperoleh Player.
 */
public class ItemBase {
    protected String name;
    protected String description;
    protected int bonusHp;
    protected int bonusAtk;
    protected int bonusDef;

    public ItemBase(String name, String description, int bonusHp, int bonusAtk, int bonusDef) {
        this.name = name;
        this.description = description;
        this.bonusHp = bonusHp;
        this.bonusAtk = bonusAtk;
        this.bonusDef = bonusDef;
    }

    public void applyPlayer(Player player) {
        if (bonusHp != 0) player.addHp(bonusHp);
        if (bonusAtk != 0) player.addAtk(bonusAtk);
        if (bonusDef != 0) player.addDef(bonusDef);
    }

    public void onDodgeSuccess(Player player) { }

    public String getName() { return name; }

    public String getDescription() { return description; }
}
