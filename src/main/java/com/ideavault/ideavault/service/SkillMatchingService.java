package com.ideavault.ideavault.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
public class SkillMatchingService {

    public List<String> findMatchingSkills(
            String studentSkills,
            String requiredSkills) {

        Set<String> studentSkillSet = parseSkills(studentSkills);

        List<String> matchingSkills = new ArrayList<>();

        for (String required : parseSkills(requiredSkills)) {

            if (studentSkillSet.contains(required)) {
                matchingSkills.add(required);
            }
        }

        return matchingSkills;
    }

    public double calculateMatchPercentage(
            String studentSkills,
            String requiredSkills) {

        Set<String> requiredSkillSet = parseSkills(requiredSkills);

        if (requiredSkillSet.isEmpty()) {
            return 0.0;
        }

        List<String> matchingSkills =
                findMatchingSkills(studentSkills, requiredSkills);

        return (matchingSkills.size() * 100.0)
                / requiredSkillSet.size();
    }

    /**
     * Splits a comma-separated skill list into distinct, lower-cased,
     * trimmed skills. Blank entries (from inputs such as "Java,,MySQL" or
     * "Java, MySQL, ") are ignored so they neither count as a required skill
     * nor match each other.
     */
    private Set<String> parseSkills(String skills) {

        Set<String> parsed = new LinkedHashSet<>();

        if (skills == null) {
            return parsed;
        }

        for (String skill : skills.toLowerCase().split(",")) {

            String trimmed = skill.trim();

            if (!trimmed.isEmpty()) {
                parsed.add(trimmed);
            }
        }

        return parsed;
    }
}
