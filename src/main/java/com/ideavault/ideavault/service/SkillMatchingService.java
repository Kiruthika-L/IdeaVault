package com.ideavault.ideavault.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SkillMatchingService {

    public List<String> findMatchingSkills(
            String studentSkills,
            String requiredSkills) {

        List<String> matchingSkills = new ArrayList<>();

        if (studentSkills == null || requiredSkills == null) {
            return matchingSkills;
        }

        String[] studentSkillList =
                studentSkills.toLowerCase().split(",");

        String[] requiredSkillList =
                requiredSkills.toLowerCase().split(",");

        for (String requiredSkill : requiredSkillList) {

            String required =
                    requiredSkill.trim();

            for (String studentSkill : studentSkillList) {

                String student =
                        studentSkill.trim();

                if (student.equals(required)) {

                    matchingSkills.add(required);

                    break;
                }
            }
        }

        return matchingSkills;
    }
    public double calculateMatchPercentage(
            String studentSkills,
            String requiredSkills) {

        if (studentSkills == null ||
                requiredSkills == null ||
                requiredSkills.trim().isEmpty()) {

            return 0.0;
        }

        List<String> matchingSkills =
                findMatchingSkills(studentSkills, requiredSkills);

        String[] requiredSkillList =
                requiredSkills.split(",");

        return (matchingSkills.size() * 100.0)
                / requiredSkillList.length;
    }
}