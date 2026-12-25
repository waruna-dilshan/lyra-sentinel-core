package com.lyraintelligence.sentinel.service;

import com.lyraintelligence.sentinel.domain.entity.Account;
import com.lyraintelligence.sentinel.domain.rules.RiskRule;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class RiskEngineService {

    private final List<RiskRule> riskRules;

    public RiskEngineService(List<RiskRule> riskRules) {
        this.riskRules = riskRules;
    }

    public RiskAssessment evaluatedRisk(Account source,Account target, BigDecimal amount){
        int totalScore = 0;
        List<String> triggeredReasons = new ArrayList<>();
        for (RiskRule rule : riskRules) {
            int score = rule.evaluate(source,target,amount);
            if(score > 0){
                totalScore += score;
                triggeredReasons.add(rule.getRuleName() + ": " + rule.getReason());
            }
        }
        int finalScore = Math.min(totalScore, 100);
        boolean isBlocked = finalScore >= 70;

        return new RiskAssessment(finalScore, isBlocked, triggeredReasons);
    }

    // Simple Java Record to hold the result cleanly
    public record RiskAssessment(int score, boolean blocked, List<String> reasons) {}

}
