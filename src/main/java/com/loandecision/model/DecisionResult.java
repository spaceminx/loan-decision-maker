package com.loandecision.model;

public class DecisionResult {
    String decision;
    int amount;
    int loanPeriod;

    public DecisionResult(String decision, int amount, int loanPeriod){
        this.decision = decision;
        this.amount = amount;
        this.loanPeriod = loanPeriod;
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

    public int getLoanPeriod() {
        return loanPeriod;
    }

    public void setLoanPeriod(int loanPeriod) {
        this.loanPeriod = loanPeriod;
    }
}

