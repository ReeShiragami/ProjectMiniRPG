package rpg.data;

import java.util.List;
import rpg.model.Boss;
import rpg.model.BossPhase;
import rpg.model.Enemy;

public final class EnemyFactory {
    private EnemyFactory() {
    }

    public static Enemy sangPenjaga() {
        return new Enemy("Sang Penjaga", 200, 60, 30, 0.0, 0.0, 0.0, 0);
    }

    public static Enemy mayatHidup() {
        return new Enemy("Mayat Hidup", 180, 35, 10, 0.0, 0.0, 0.0, 0);
    }

    public static Enemy penyihir() {
        return new Enemy("Penyihir Menara", 200, 60, 0, 0.40, 0.0, 0.0, 0);
    }

    public static Enemy beruangBesarCokelat() {
        return new Enemy("Beruang Besar Cokelat", 250, 70, 40, 0.0, 0.40, 0.0, 0);
    }

    public static Boss rajaIblis() {
        BossPhase v1 = new BossPhase("Raja Iblis v1", 400, 120, 80, 0.35, 3);
        BossPhase v2 = new BossPhase("Raja Iblis v2", 280, 125, 100, 0.50, 4);
        return new Boss(List.of(v1, v2));
    }
}