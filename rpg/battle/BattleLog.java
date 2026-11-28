/*
CONTOH CARA PENGGUNAAN ActionResult di BattleLog untuk membuat dialog

public void printResult(ActionResult r) {
    if (r == null) return;

    switch (r.type()) {
        case "ATTACK" -> {
            // Menampilkan nama penyerang, target, dan jumlah damage
            System.out.println(r.actorName() + " menyerang " + r.targetName()
                    + " sebesar " + r.damage() + " damage!");

            // Cek efek tambahan seperti DOT atau Heal Penyihir
            if (r.appliedEffect() != null) {
                System.out.println("Gawat! " + r.targetName()
                        + " terkena efek " + r.appliedEffect() + "!");
        }
    }
}
*/