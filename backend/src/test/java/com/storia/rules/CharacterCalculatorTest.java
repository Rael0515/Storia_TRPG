package com.storia.rules;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CharacterCalculatorTest {

    private final CharacterCalculator calculator = new CharacterCalculator();

    @Test
    @DisplayName("인간 파이터")
    void humanFighter() {
        CharacterSheet sheet = calculate(Origin.HUMAN, CharacterClass.FIGHTER,
                new AbilityScores(15, 13, 14, 8, 12, 10),
                Skill.ATHLETICS, Skill.PERCEPTION);

        assertThat(sheet.abilityScores()).isEqualTo(new AbilityScores(16, 14, 15, 9, 13, 11));
        assertByAbility(sheet.modifiers(), 3, 2, 2, -1, 1, 0);
        assertThat(sheet.hitPoints()).isEqualTo(12);
        assertThat(sheet.armorClass()).isEqualTo(18);
        assertThat(sheet.initiative()).isEqualTo(2);
        assertThat(sheet.speed()).isEqualTo(30);
        assertByAbility(sheet.savingThrows(), 5, 2, 4, -1, 1, 0);
        assertProficientSkills(sheet, Skill.ATHLETICS, Skill.PERCEPTION);
        assertSkillBonuses(sheet,
                5,
                2, 2, 2,
                -1, -1, -1, -1, -1,
                1, 1, 1, 3, 1,
                0, 0, 0, 0);
    }

    @Test
    @DisplayName("하이 엘프 위저드, 감지는 종족이 줌")
    void highElfWizard() {
        CharacterSheet sheet = calculate(Origin.HIGH_ELF, CharacterClass.WIZARD,
                new AbilityScores(8, 14, 13, 15, 12, 10),
                Skill.ARCANA, Skill.INVESTIGATION);

        assertThat(sheet.abilityScores()).isEqualTo(new AbilityScores(8, 16, 13, 16, 12, 10));
        assertByAbility(sheet.modifiers(), -1, 3, 1, 3, 1, 0);
        assertThat(sheet.hitPoints()).isEqualTo(7);
        assertThat(sheet.armorClass()).isEqualTo(13);
        assertThat(sheet.initiative()).isEqualTo(3);
        assertThat(sheet.speed()).isEqualTo(30);
        assertByAbility(sheet.savingThrows(), -1, 3, 1, 5, 3, 0);
        assertProficientSkills(sheet, Skill.ARCANA, Skill.INVESTIGATION, Skill.PERCEPTION);
        assertSkillBonuses(sheet,
                -1,
                3, 3, 3,
                5, 3, 5, 3, 3,
                1, 1, 1, 3, 1,
                0, 0, 0, 0);
    }

    @Test
    @DisplayName("언덕 드워프 클레릭")
    void hillDwarfCleric() {
        CharacterSheet sheet = calculate(Origin.HILL_DWARF, CharacterClass.CLERIC,
                new AbilityScores(14, 8, 13, 10, 15, 12),
                Skill.MEDICINE, Skill.RELIGION);

        assertThat(sheet.abilityScores()).isEqualTo(new AbilityScores(14, 8, 15, 10, 16, 12));
        assertByAbility(sheet.modifiers(), 2, -1, 2, 0, 3, 1);
        assertThat(sheet.hitPoints()).isEqualTo(11);
        assertThat(sheet.armorClass()).isEqualTo(15);
        assertThat(sheet.initiative()).isEqualTo(-1);
        assertThat(sheet.speed()).isEqualTo(25);
        assertByAbility(sheet.savingThrows(), 2, -1, 2, 0, 5, 3);
        assertProficientSkills(sheet, Skill.MEDICINE, Skill.RELIGION);
        assertSkillBonuses(sheet,
                2,
                -1, -1, -1,
                0, 0, 0, 0, 2,
                3, 3, 5, 3, 3,
                1, 1, 1, 1);
    }

    @Test
    @DisplayName("라이트풋 하플링 로그")
    void lightfootHalflingRogue() {
        CharacterSheet sheet = calculate(Origin.LIGHTFOOT_HALFLING, CharacterClass.ROGUE,
                new AbilityScores(8, 15, 14, 13, 12, 10),
                Skill.STEALTH, Skill.SLEIGHT_OF_HAND, Skill.INVESTIGATION, Skill.DECEPTION);

        assertThat(sheet.abilityScores()).isEqualTo(new AbilityScores(8, 17, 14, 13, 12, 11));
        assertByAbility(sheet.modifiers(), -1, 3, 2, 1, 1, 0);
        assertThat(sheet.hitPoints()).isEqualTo(10);
        assertThat(sheet.armorClass()).isEqualTo(14);
        assertThat(sheet.initiative()).isEqualTo(3);
        assertThat(sheet.speed()).isEqualTo(25);
        assertByAbility(sheet.savingThrows(), -1, 5, 2, 3, 1, 0);
        assertProficientSkills(sheet,
                Skill.STEALTH, Skill.SLEIGHT_OF_HAND, Skill.INVESTIGATION, Skill.DECEPTION);
        assertSkillBonuses(sheet,
                -1,
                3, 5, 5,
                1, 1, 3, 1, 1,
                1, 1, 1, 1, 1,
                2, 0, 0, 0);
    }

    @Test
    @DisplayName("체인 메일은 최종 근력 13부터 속도 유지")
    void chainMailKeepsSpeedAtRequiredStrength() {
        CharacterSheet sheet = calculate(Origin.HUMAN, CharacterClass.FIGHTER,
                new AbilityScores(12, 15, 14, 13, 10, 8),
                Skill.ATHLETICS, Skill.PERCEPTION);

        assertThat(sheet.speed()).isEqualTo(30);
    }

    @Test
    @DisplayName("체인 메일은 최종 근력 12면 속도 10 감소")
    void chainMailReducesSpeedBelowRequiredStrength() {
        CharacterSheet sheet = calculate(Origin.HIGH_ELF, CharacterClass.FIGHTER,
                new AbilityScores(12, 15, 14, 13, 10, 8),
                Skill.ATHLETICS, Skill.HISTORY);

        assertThat(sheet.speed()).isEqualTo(20);
    }

    @Test
    @DisplayName("드워프는 근력이 모자라도 속도 유지")
    void dwarfKeepsSpeedInHeavyArmor() {
        CharacterSheet sheet = calculate(Origin.HILL_DWARF, CharacterClass.FIGHTER,
                new AbilityScores(8, 15, 14, 13, 12, 10),
                Skill.ATHLETICS, Skill.PERCEPTION);

        assertThat(sheet.speed()).isEqualTo(25);
    }

    @Test
    @DisplayName("체인 메일 AC는 민첩 보정치가 음수여도 그대로")
    void chainMailIgnoresNegativeDexterity() {
        CharacterSheet sheet = calculate(Origin.HILL_DWARF, CharacterClass.FIGHTER,
                new AbilityScores(15, 8, 14, 13, 12, 10),
                Skill.ATHLETICS, Skill.PERCEPTION);

        assertThat(sheet.armorClass()).isEqualTo(18);
    }

    @Test
    @DisplayName("스케일 메일 AC는 민첩 보정치를 2까지만 더함")
    void scaleMailCapsDexterity() {
        CharacterSheet sheet = calculate(Origin.HUMAN, CharacterClass.CLERIC,
                new AbilityScores(8, 15, 13, 10, 14, 12),
                Skill.MEDICINE, Skill.RELIGION);

        assertThat(sheet.modifiers()).containsEntry(Ability.DEXTERITY, 3);
        assertThat(sheet.armorClass()).isEqualTo(18);
    }

    private CharacterSheet calculate(Origin origin, CharacterClass characterClass,
                                     AbilityScores baseScores, Skill... chosenSkills) {
        return calculator.calculate(
                new CharacterInput(origin, characterClass, baseScores, List.of(chosenSkills)));
    }

    //근력, 민첩, 건강, 지능, 지혜, 매력 순서
    private void assertByAbility(Map<Ability, Integer> actual, int strength, int dexterity,
                                 int constitution, int intelligence, int wisdom, int charisma) {
        assertThat(actual).containsExactlyInAnyOrderEntriesOf(Map.of(
                Ability.STRENGTH, strength,
                Ability.DEXTERITY, dexterity,
                Ability.CONSTITUTION, constitution,
                Ability.INTELLIGENCE, intelligence,
                Ability.WISDOM, wisdom,
                Ability.CHARISMA, charisma));
    }

    private void assertProficientSkills(CharacterSheet sheet, Skill... expected) {
        assertThat(sheet.skills().entrySet())
                .filteredOn(entry -> entry.getValue().proficient())
                .extracting(Map.Entry::getKey)
                .containsExactlyInAnyOrder(expected);
    }

    // Skill 선언 순서, 한 줄이 능력치 하나 (근력, 민첩, 지능, 지혜, 매력)
    private void assertSkillBonuses(CharacterSheet sheet, Integer... expected) {
        assertThat(sheet.skills().keySet()).containsExactly(Skill.values());
        assertThat(sheet.skills().values())
                .extracting(CharacterSheet.SkillBonus::bonus)
                .containsExactly(expected);
    }

}
