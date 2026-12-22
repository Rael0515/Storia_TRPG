package com.storia.rules;

import java.util.Set;

// 클래스별 HP, 숙련, 고정 장비 값
public enum CharacterClass {
    FIGHTER(
            10,
            Set.of(Ability.STRENGTH, Ability.CONSTITUTION),
            2,
            Set.of(Skill.ACROBATICS, Skill.ANIMAL_HANDLING, Skill.ATHLETICS, Skill.HISTORY,
                    Skill.INSIGHT, Skill.INTIMIDATION, Skill.PERCEPTION, Skill.SURVIVAL),
            Armor.CHAIN_MAIL, true),
    WIZARD(
            6,
            Set.of(Ability.INTELLIGENCE, Ability.WISDOM),
            2,
            Set.of(Skill.ARCANA, Skill.HISTORY, Skill.INSIGHT, Skill.INVESTIGATION,
                    Skill.MEDICINE, Skill.RELIGION),
            Armor.NONE, false),
    CLERIC(
            8,
            Set.of(Ability.WISDOM, Ability.CHARISMA),
            2,
            Set.of(Skill.HISTORY, Skill.INSIGHT, Skill.MEDICINE, Skill.PERSUASION,
                    Skill.RELIGION),
            Armor.SCALE_MAIL, true),
    ROGUE(
            8,
            Set.of(Ability.DEXTERITY, Ability.INTELLIGENCE),
            4,
            Set.of(Skill.ACROBATICS, Skill.ATHLETICS, Skill.DECEPTION, Skill.INSIGHT,
                    Skill.INTIMIDATION, Skill.INVESTIGATION, Skill.PERCEPTION, Skill.PERFORMANCE,
                    Skill.PERSUASION, Skill.SLEIGHT_OF_HAND, Skill.STEALTH),
            Armor.LEATHER, false);

    private final int hitDie;
    private final Set<Ability> savingThrowProficiencies;
    private final int skillChoiceCount;
    private final Set<Skill> skillChoices;
    private final Armor armor;
    private final boolean shield;

    CharacterClass(int hitDie, Set<Ability> savingThrowProficiencies, int skillChoiceCount,
                   Set<Skill> skillChoices, Armor armor, boolean shield) {
        this.hitDie = hitDie;
        this.savingThrowProficiencies = savingThrowProficiencies;
        this.skillChoiceCount = skillChoiceCount;
        this.skillChoices = skillChoices;
        this.armor = armor;
        this.shield = shield;
    }

    public int hitDie() {
        return hitDie;
    }

    public Set<Ability> savingThrowProficiencies() {
        return savingThrowProficiencies;
    }

    public int skillChoiceCount() {
        return skillChoiceCount;
    }

    public Set<Skill> skillChoices() {
        return skillChoices;
    }

    public Armor armor() {
        return armor;
    }

    public boolean hasShield() {
        return shield;
    }
}
