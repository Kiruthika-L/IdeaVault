package com.ideavault.ideavault.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

class SkillMatchingServiceTest {

    private final SkillMatchingService service = new SkillMatchingService();

    @Test
    void findsMatchingSkillsIgnoringCaseAndWhitespace() {
        assertThat(service.findMatchingSkills(
                "Java,  python , Spring Boot",
                "java, Spring Boot, MySQL"))
                .containsExactly("java", "spring boot");
    }

    @Test
    void calculatesPercentageFromReadmeExample() {
        assertThat(service.calculateMatchPercentage(
                "Java, Python, Spring Boot",
                "Java, Spring Boot, MySQL"))
                .isCloseTo(66.67, within(0.01));
    }

    @ParameterizedTest(name = "required=\"{0}\"")
    @CsvSource(delimiter = '|', value = {
            "'Java, MySQL, '",   // quoted: CsvSource trims unquoted values
            "Java,,MySQL",
            ",Java,MySQL",
            "Java , mysql , JAVA"
    })
    void blankAndDuplicateRequiredSkillsDoNotLowerTheScore(String required) {
        assertThat(service.calculateMatchPercentage("Java, MySQL", required))
                .isEqualTo(100.0);
        assertThat(service.findMatchingSkills("Java, MySQL", required))
                .containsExactly("java", "mysql");
    }

    @Test
    void blankEntriesNeverMatchEachOther() {
        assertThat(service.findMatchingSkills("Java, , Python", "Java, , MySQL"))
                .containsExactly("java");
        assertThat(service.calculateMatchPercentage("Java, , Python", "Java, , MySQL"))
                .isEqualTo(50.0);
    }

    @Test
    void noMatchGivesZero() {
        assertThat(service.findMatchingSkills("Python", "Java")).isEmpty();
        assertThat(service.calculateMatchPercentage("Python", "Java")).isZero();
    }

    @Test
    void nullOrBlankInputsAreHandledSafely() {
        assertThat(service.findMatchingSkills(null, "Java")).isEmpty();
        assertThat(service.findMatchingSkills("Java", null)).isEmpty();
        assertThat(service.calculateMatchPercentage(null, "Java")).isZero();
        assertThat(service.calculateMatchPercentage("Java", null)).isZero();
        assertThat(service.calculateMatchPercentage("Java", "   ")).isZero();
        assertThat(service.calculateMatchPercentage("Java", " , ,")).isZero();
    }
}
