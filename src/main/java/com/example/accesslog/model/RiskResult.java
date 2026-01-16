package com.example.accesslog.model;

import java.util.ArrayList;
import java.util.List;

public class RiskResult {

    private int score;
    private final List<String> reasons = new ArrayList<>();

    public void add(int value, String reason) {
        this.score += value;
        this.reasons.add(reason);
    }

    public int getScore() {
        return score;
    }

    public List<String> getReasons() {
        return reasons;
    }

    public String level() {
        if (score >= 150) return "CRITICO";
        if (score >= 80)  return "ALTO";
        if (score >= 40)  return "MEDIO";
        return "BAIXO";
    }
}
