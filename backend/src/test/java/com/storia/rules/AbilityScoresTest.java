package com.storia.rules;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class AbilityScoresTest {

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource({
            "8, -1",
            "9, -1",
            "10, 0",
            "11, 0",
            "15, 2",
            "16, 3"
    })
    void modifierRoundsDown(int score, int expected) {
        AbilityScores scores = new AbilityScores(score, 10, 10, 10, 10, 10);

        assertThat(scores.modifier(Ability.STRENGTH)).isEqualTo(expected);
    }

}
