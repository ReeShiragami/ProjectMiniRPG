package rpg.data;

import java.util.function.Consumer;
import rpg.model.ItemBase;
import rpg.model.Player;

public final class ItemsFactory {
    private ItemsFactory() { }

    public static final String ZIRAH_BESI_RINGAN = "Zirah Besi Ringan";
    public static final String LIONTIN_HIJAU     = "Liontin Hijau";
    public static final String RUNE_PAHLAWAN     = "Rune Pahlawan";

    public static ItemBase createZirahBesiRingan() {
        return new ItemBase(ZIRAH_BESI_RINGAN, "+40 Defense", 0, 0, 40);
    }

    public static ItemBase createLiontinHijau() {
        return new ItemBase(LIONTIN_HIJAU, "Memulihkan maksimal 90 HP saat berhasil Dodge", 0, 0, 0) {
            @Override
            public void onDodgeSuccess(Player player) {
                player.heal(90);
            }
        };
    }

    public static ItemBase createRunePahlawan() {
        return new ItemBase(RUNE_PAHLAWAN, "+15 Attack, +15 Defense", 0, 15, 15);
    }

    // Versi Consumer<Player> untuk langsung dipakai oleh RewardScene di StoryFactory
    public static Consumer<Player> zirahBesiRingan() {
        return createZirahBesiRingan()::applyPlayer;
    }

    public static Consumer<Player> liontinHijau() {
        ItemBase item = createLiontinHijau();
        return player -> {
            item.applyPlayer(player);
            player.addItem(item);
        };
    }

    public static Consumer<Player> runePahlawan() {
        return createRunePahlawan()::applyPlayer;
    }
}
