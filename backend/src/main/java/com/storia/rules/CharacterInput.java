package com.storia.rules;

import java.util.List;

// 캐릭터 생성 때 고른 값
public record CharacterInput(Origin origin, CharacterClass characterClass,
                             AbilityScores baseScores, List<Skill> chosenSkills) {

    // Set으로 받으면 중복 선택이 조용히 사라짐 -> List로 받아서 검사
    public CharacterInput {
        chosenSkills = List.copyOf(chosenSkills);
    }
}
