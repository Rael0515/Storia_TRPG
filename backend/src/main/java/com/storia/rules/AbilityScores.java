package com.storia.rules;

import java.util.List;
import java.util.Map;

// 능력치 6개 묶음
public record AbilityScores(int strength, int dexterity, int constitution,
                            int intelligence, int wisdom, int charisma) {

    public int score(Ability ability) {
        return switch (ability) {
            case STRENGTH -> strength;
            case DEXTERITY -> dexterity;
            case CONSTITUTION -> constitution;
            case INTELLIGENCE -> intelligence;
            case WISDOM -> wisdom;
            case CHARISMA -> charisma;
        };
    }

    public int modifier(Ability ability) {
        // 나눗셈(/)은 0 쪽으로 버림 -> 9가 -1이 아니라 0이 됨
        return Math.floorDiv(score(ability) - 10, 2);
    }

    public AbilityScores plus(Map<Ability, Integer> bonuses) {
        return new AbilityScores(
                strength + bonuses.getOrDefault(Ability.STRENGTH, 0),
                dexterity + bonuses.getOrDefault(Ability.DEXTERITY, 0),
                constitution + bonuses.getOrDefault(Ability.CONSTITUTION, 0),
                intelligence + bonuses.getOrDefault(Ability.INTELLIGENCE, 0),
                wisdom + bonuses.getOrDefault(Ability.WISDOM, 0),
                charisma + bonuses.getOrDefault(Ability.CHARISMA, 0));
    }

    public List<Integer> values() {
        return List.of(strength, dexterity, constitution, intelligence, wisdom, charisma);
    }
}
