package com.storia.rules;

import java.util.Map;
import java.util.Set;

// 종족별 보너스와 특성 값
public enum Origin {
    HUMAN(
            Map.of(
                    Ability.STRENGTH, 1,
                    Ability.DEXTERITY, 1,
                    Ability.CONSTITUTION, 1,
                    Ability.INTELLIGENCE, 1,
                    Ability.WISDOM, 1,
                    Ability.CHARISMA, 1),
            30, 0, false, Set.of()),
    HIGH_ELF(
            Map.of(Ability.DEXTERITY, 2, Ability.INTELLIGENCE, 1),
            30, 0, false, Set.of(Skill.PERCEPTION)),
    HILL_DWARF(
            Map.of(Ability.CONSTITUTION, 2, Ability.WISDOM, 1),
            25, 1, true, Set.of()),
    LIGHTFOOT_HALFLING(
            Map.of(Ability.DEXTERITY, 2, Ability.CHARISMA, 1),
            25, 0, false, Set.of());

    private final Map<Ability, Integer> abilityBonuses;
    private final int speed;
    private final int hitPointBonusPerLevel;
    private final boolean ignoresArmorSpeedPenalty;
    private final Set<Skill> grantedSkills;

    Origin(Map<Ability, Integer> abilityBonuses, int speed, int hitPointBonusPerLevel,
           boolean ignoresArmorSpeedPenalty, Set<Skill> grantedSkills) {
        this.abilityBonuses = abilityBonuses;
        this.speed = speed;
        this.hitPointBonusPerLevel = hitPointBonusPerLevel;
        this.ignoresArmorSpeedPenalty = ignoresArmorSpeedPenalty;
        this.grantedSkills = grantedSkills;
    }

    public Map<Ability, Integer> abilityBonuses() {
        return abilityBonuses;
    }

    public int speed() {
        return speed;
    }

    public int hitPointBonusPerLevel() {
        return hitPointBonusPerLevel;
    }

    public boolean ignoresArmorSpeedPenalty() {
        return ignoresArmorSpeedPenalty;
    }

    public Set<Skill> grantedSkills() {
        return grantedSkills;
    }
}
