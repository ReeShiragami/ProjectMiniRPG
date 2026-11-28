package rpg.model;

public record ActionResult(
    String type,          // "ATTACK", "SKILL", "SKILL_COOLDOWN", "DODGE_READY", "DODGED", "REGEN", "END_ROUND", "BOSS_PHASE"
    String actorName,
    String targetName,
    int damage,
    int heal,
    String appliedEffect  // "AtkBuff", "Regen", "Bleed", "Burn", atau null
) {}