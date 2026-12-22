package com.storia.rules;

import com.storia.rules.CharacterSheet.SkillBonus;
import com.storia.rules.InvalidCharacterException.Reason;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

// 1레벨 캐릭터 수치 계산
public class CharacterCalculator {

    private static final List<Integer> STANDARD_ARRAY = List.of(8, 10, 12, 13, 14, 15);
    private static final int PROFICIENCY_BONUS = 2;
    private static final int SHIELD_BONUS = 2;
    private static final int ARMOR_SPEED_PENALTY = 10;

    public CharacterSheet calculate(CharacterInput input) {
        validateScores(input.baseScores());
        validateSkills(input);

        Origin origin = input.origin();
        CharacterClass characterClass = input.characterClass();
        AbilityScores scores = input.baseScores().plus(origin.abilityBonuses());

        return new CharacterSheet(
                scores,
                modifiers(scores),
                hitPoints(origin, characterClass, scores),
                armorClass(characterClass, scores),
                scores.modifier(Ability.DEXTERITY),
                speed(origin, characterClass, scores),
                savingThrows(characterClass, scores),
                skills(input, scores));
    }

    private void validateScores(AbilityScores baseScores) {
        if (!baseScores.values().stream().sorted().toList().equals(STANDARD_ARRAY)) {
            throw new InvalidCharacterException(Reason.INVALID_ABILITY_SCORES);
        }
    }

    private void validateSkills(CharacterInput input) {
        List<Skill> chosen = input.chosenSkills();

        if (chosen.size() != input.characterClass().skillChoiceCount()) {
            throw new InvalidCharacterException(Reason.INVALID_SKILL_COUNT);
        }
        if (Set.copyOf(chosen).size() != chosen.size()) {
            throw new InvalidCharacterException(Reason.DUPLICATE_SKILL);
        }
        if (!input.characterClass().skillChoices().containsAll(chosen)) {
            throw new InvalidCharacterException(Reason.SKILL_NOT_IN_CLASS_LIST);
        }
        if (!Collections.disjoint(input.origin().grantedSkills(), chosen)) {
            throw new InvalidCharacterException(Reason.SKILL_ALREADY_GRANTED);
        }
    }

    private Map<Ability, Integer> modifiers(AbilityScores scores) {
        Map<Ability, Integer> modifiers = new EnumMap<>(Ability.class);
        for (Ability ability : Ability.values()) {
            modifiers.put(ability, scores.modifier(ability));
        }
        return modifiers;
    }

    private int hitPoints(Origin origin, CharacterClass characterClass, AbilityScores scores) {
        return characterClass.hitDie()
                + scores.modifier(Ability.CONSTITUTION)
                + origin.hitPointBonusPerLevel();
    }

    private int armorClass(CharacterClass characterClass, AbilityScores scores) {
        int armorClass = characterClass.armor().armorClass(scores.modifier(Ability.DEXTERITY));
        return characterClass.hasShield() ? armorClass + SHIELD_BONUS : armorClass;
    }

    private int speed(Origin origin, CharacterClass characterClass, AbilityScores scores) {
        boolean tooHeavy =
                scores.score(Ability.STRENGTH) < characterClass.armor().requiredStrength();
        if (tooHeavy && !origin.ignoresArmorSpeedPenalty()) {
            return origin.speed() - ARMOR_SPEED_PENALTY;
        }
        return origin.speed();
    }

    private Map<Ability, Integer> savingThrows(CharacterClass characterClass,
                                               AbilityScores scores) {
        Map<Ability, Integer> savingThrows = new EnumMap<>(Ability.class);
        for (Ability ability : Ability.values()) {
            boolean proficient = characterClass.savingThrowProficiencies().contains(ability);
            savingThrows.put(ability, bonus(scores, ability, proficient));
        }
        return savingThrows;
    }

    private Map<Skill, SkillBonus> skills(CharacterInput input, AbilityScores scores) {
        Set<Skill> proficientSkills = EnumSet.copyOf(input.chosenSkills());
        proficientSkills.addAll(input.origin().grantedSkills());

        Map<Skill, SkillBonus> skills = new EnumMap<>(Skill.class);
        for (Skill skill : Skill.values()) {
            boolean proficient = proficientSkills.contains(skill);
            skills.put(skill, new SkillBonus(bonus(scores, skill.ability(), proficient), proficient));
        }
        return skills;
    }

    private int bonus(AbilityScores scores, Ability ability, boolean proficient) {
        return scores.modifier(ability) + (proficient ? PROFICIENCY_BONUS : 0);
    }
}
