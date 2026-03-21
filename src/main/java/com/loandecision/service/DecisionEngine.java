package com.loandecision.service;

import com.loandecision.model.DecisionResult;

public class DecisionEngine {

    /**
     * Finds the first loan amount >= 2000 by increasing the loan period up to 60 months.
     * @return [amount, period] or [0,0] if no valid solution was found.
     */
    int[] findFirstValidLoan(int loanPeriod, int creditModifier){
        int newMaxLoan;
        for (int i = loanPeriod; i <= 60; i++) {
            newMaxLoan = creditModifier * i;
            if (newMaxLoan >= 2000 && newMaxLoan <= 10000) {
                return new int[] {newMaxLoan, i};
            }
        }
        return new int[] {0, 0};
    }

    /**
     * Evaluates a loan request and a decision with the maximum approved loan amount.
     * If the input period does not allow a valid loan, a longer period is searched.
     * @return DecisionResult containing decision, amount and loan period.
     */
    public DecisionResult decision(int creditModifier, int loanAmount, int loanPeriod) {

        if (loanAmount < 2000 || loanAmount > 10000) {
            throw new IllegalArgumentException("Loan amount must be between 2000 and 10000");
        }
        if (loanPeriod < 12 || loanPeriod > 60) {
            throw new IllegalArgumentException("Loan period must be between 12 and 60 months");
        }

        int maxLoan = creditModifier * loanPeriod;

        // Case, if user has  max loan lower than 2000 for current period
        if (maxLoan < 2000) {
            int[] result = findFirstValidLoan(loanPeriod, creditModifier);

            int firstValidLoan = result[0];
            int newValidPeriod = result[1];

            if (firstValidLoan == 0){
                return new DecisionResult("negative", 0, 0);
            }
            if (firstValidLoan < loanAmount){
                return new DecisionResult("negative", firstValidLoan, newValidPeriod);
            }

            return new DecisionResult("positive", firstValidLoan, newValidPeriod);

        }
        // Case, if user has max loan over 10000
        if (maxLoan > 10000) {
            if (10000 >= loanAmount) {
                return new DecisionResult("positive", 10000, loanPeriod);
            }
            return new DecisionResult("negative", 10000, loanPeriod);
        }
        // Normal case (max loan in between 2000 and 10000)
        else {
            if (maxLoan >= loanAmount) {
                return new DecisionResult("positive", maxLoan, loanPeriod);
            }
            else{
                return new DecisionResult("negative", maxLoan, loanPeriod);
            }
        }
    }
}
