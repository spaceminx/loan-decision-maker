package com.loandecision.model;

public class DecisionResult {
    String decision;
    int amount;

    public DecisionResult(String decision, int amount){
        this.decision = decision;
        this.amount = amount;
    }

    public String getDecision() {
        return decision;
    }

    public void setDecision(String decision) {
        this.decision = decision;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }
}

