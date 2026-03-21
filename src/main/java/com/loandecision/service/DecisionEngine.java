package com.loandecision.service;

import com.loandecision.model.DecisionResult;

public class DecisionEngine {

    int findFirstValidLoan(int loanPeriod, int creditModifier){
        int newMaxLoan;
        for (int i = loanPeriod; i <= 60; i++) {
            newMaxLoan = creditModifier * i;
            if (newMaxLoan >= 2000 && newMaxLoan <= 10000) {
                return newMaxLoan;
            }
        }
        return 0;
    }

    public DecisionResult decision(int creditModifier, int loanAmount, int loanPeriod) {

        if (loanAmount < 2000 || loanAmount > 10000) {
            throw new IllegalArgumentException("Loan amount must be between 2000 and 10000");
        }
        if (loanPeriod < 12 || loanPeriod > 60) {
            throw new IllegalArgumentException("Loan period must be between 12 and 60 months");
        }

        int maxLoan = creditModifier * loanPeriod;

        if (maxLoan < 2000) {
            int firstValidLoan = findFirstValidLoan(loanPeriod, creditModifier);

            if (firstValidLoan == 0){
                return new DecisionResult("negative", 0);
            }
            if(firstValidLoan < loanAmount){
                return  new DecisionResult("negative", firstValidLoan);
            }
            return new DecisionResult("positive", firstValidLoan);

        }
        // if requester max loan is over 10k
        if (maxLoan > 10000) {
            if (10000 >= loanAmount) {
                return new DecisionResult("positive", 10000);
            }
            return new DecisionResult("negative", 10000);
        }
        else {
            if (maxLoan >= loanAmount) {
                return new DecisionResult("positive", maxLoan);
            }
            else{
                return new DecisionResult("negative", maxLoan);
            }
        }

    }
}
