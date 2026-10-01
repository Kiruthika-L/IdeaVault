package com.ideavault.ideavault.controller;

import com.ideavault.ideavault.service.SkillMatchingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matching")
public class SkillMatchingController {

    private final SkillMatchingService skillMatchingService;

    public SkillMatchingController(
            SkillMatchingService skillMatchingService) {

        this.skillMatchingService = skillMatchingService;
    }

    @GetMapping
    public MatchingResponse calculateMatch(
            @RequestParam String studentSkills,
            @RequestParam String requiredSkills) {

        List<String> matchingSkills =
                skillMatchingService.findMatchingSkills(
                        studentSkills,
                        requiredSkills
                );

        double percentage =
                skillMatchingService.calculateMatchPercentage(
                        studentSkills,
                        requiredSkills
                );

        return new MatchingResponse(
                matchingSkills,
                percentage
        );
    }

    public static class MatchingResponse {

        private List<String> matchingSkills;
        private double matchPercentage;

        public MatchingResponse(
                List<String> matchingSkills,
                double matchPercentage) {

            this.matchingSkills = matchingSkills;
            this.matchPercentage = matchPercentage;
        }

        public List<String> getMatchingSkills() {
            return matchingSkills;
        }

        public double getMatchPercentage() {
            return matchPercentage;
        }
    }
}