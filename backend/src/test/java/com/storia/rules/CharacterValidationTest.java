package com.storia.rules;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowableOfType;

import com.storia.rules.InvalidCharacterException.Reason;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

class CharacterValidationTest {

    private static final AbilityScores VALID_SCORES = new AbilityScores(15, 14, 13, 12, 10, 8);

    private final CharacterCalculator calculator = new CharacterCalculator();

    @Test
    @DisplayName("같은 능력치를 두 번 쓰면 거절")
    void rejectsRepeatedScore() {
        assertRejected(Reason.INVALID_ABILITY_SCORES, Origin.HUMAN, CharacterClass.FIGHTER,
                new AbilityScores(15, 15, 13, 12, 10, 8),
                Skill.ATHLETICS, Skill.PERCEPTION);
    }

    @Test
    @DisplayName("목록에 없는 능력치는 거절")
    void rejectsUnknownScore() {
        assertRejected(Reason.INVALID_ABILITY_SCORES, Origin.HUMAN, CharacterClass.FIGHTER,
                new AbilityScores(16, 14, 13, 12, 10, 8),
                Skill.ATHLETICS, Skill.PERCEPTION);
    }

    @Test
    @DisplayName("기술이 모자라면 거절")
    void rejectsTooFewSkills() {
        assertRejected(Reason.INVALID_SKILL_COUNT, Origin.HUMAN, CharacterClass.FIGHTER,
                VALID_SCORES,
                Skill.ATHLETICS);
    }

    @Test
    @DisplayName("기술이 넘치면 거절")
    void rejectsTooManySkills() {
        assertRejected(Reason.INVALID_SKILL_COUNT, Origin.HUMAN, CharacterClass.FIGHTER,
                VALID_SCORES,
                Skill.ATHLETICS, Skill.PERCEPTION, Skill.SURVIVAL);
    }

    @Test
    @DisplayName("로그는 기술 2개면 거절")
    void rejectsTwoSkillsForRogue() {
        assertRejected(Reason.INVALID_SKILL_COUNT, Origin.HUMAN, CharacterClass.ROGUE,
                VALID_SCORES,
                Skill.STEALTH, Skill.DECEPTION);
    }

    @Test
    @DisplayName("같은 기술을 두 번 고르면 거절")
    void rejectsDuplicateSkill() {
        assertRejected(Reason.DUPLICATE_SKILL, Origin.HUMAN, CharacterClass.FIGHTER,
                VALID_SCORES,
                Skill.ATHLETICS, Skill.ATHLETICS);
    }

    @Test
    @DisplayName("클래스 목록에 없는 기술은 거절")
    void rejectsSkillOutsideClassList() {
        assertRejected(Reason.SKILL_NOT_IN_CLASS_LIST, Origin.HUMAN, CharacterClass.WIZARD,
                VALID_SCORES,
                Skill.ARCANA, Skill.STEALTH);
    }

    @Test
    @DisplayName("하이 엘프 파이터가 감지를 고르면 거절")
    void rejectsGrantedSkillForHighElfFighter() {
        assertRejected(Reason.SKILL_ALREADY_GRANTED, Origin.HIGH_ELF, CharacterClass.FIGHTER,
                VALID_SCORES,
                Skill.ATHLETICS, Skill.PERCEPTION);
    }

    @Test
    @DisplayName("하이 엘프 로그가 감지를 고르면 거절")
    void rejectsGrantedSkillForHighElfRogue() {
        assertRejected(Reason.SKILL_ALREADY_GRANTED, Origin.HIGH_ELF, CharacterClass.ROGUE,
                VALID_SCORES,
                Skill.STEALTH, Skill.DECEPTION, Skill.INVESTIGATION, Skill.PERCEPTION);
    }

    @ParameterizedTest
    @EnumSource(value = Origin.class, names = "HIGH_ELF", mode = EnumSource.Mode.EXCLUDE)
    @DisplayName("종족이 감지를 안 주면 파이터가 감지 선택 가능")
    void acceptsPerceptionWhenNotGranted(Origin origin) {
        CharacterSheet sheet = calculator.calculate(new CharacterInput(
                origin, CharacterClass.FIGHTER, VALID_SCORES,
                List.of(Skill.ATHLETICS, Skill.PERCEPTION)));

        assertThat(sheet.skills().get(Skill.PERCEPTION).proficient()).isTrue();
    }

    private void assertRejected(Reason expected, Origin origin, CharacterClass characterClass,
                                AbilityScores baseScores, Skill... chosenSkills) {
        CharacterInput input =
                new CharacterInput(origin, characterClass, baseScores, List.of(chosenSkills));

        InvalidCharacterException exception = catchThrowableOfType(
                InvalidCharacterException.class, () -> calculator.calculate(input));

        assertThat(exception).isNotNull();
        assertThat(exception.reason()).isEqualTo(expected);
    }

}
