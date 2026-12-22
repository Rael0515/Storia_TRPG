package com.storia.rules;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

// 계산이 끝난 캐릭터 수치
public record CharacterSheet(AbilityScores abilityScores, Map<Ability, Integer> modifiers,
                             int hitPoints, int armorClass, int initiative, int speed,
                             Map<Ability, Integer> savingThrows, Map<Skill, SkillBonus> skills) {

    // Map.copyOf는 순서가 섞임 -> EnumMap으로 복사해 선언 순서 유지
    public CharacterSheet {
        modifiers = Collections.unmodifiableMap(new EnumMap<>(modifiers));
        savingThrows = Collections.unmodifiableMap(new EnumMap<>(savingThrows));
        skills = Collections.unmodifiableMap(new EnumMap<>(skills));
    }

    public record SkillBonus(int bonus, boolean proficient) {
    }
}
