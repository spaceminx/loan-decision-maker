package service;

import model.DecisionResult;

public class DecisionEngine {



    DecisionResult decision(int creditModifier, int loanAmount, int loanPeriod) {

        if (loanAmount < 2000 || loanAmount > 10000) {
            throw new RuntimeException();
        }
        if (loanPeriod < 12 || loanPeriod > 60) {
            throw new RuntimeException();
        }

        // arvutan antud perioodi suurima summa
        //
        int maxLoan = creditModifier * loanPeriod;
        // if requester max loan is under 2k
        if (maxLoan < 2000) {
            int newMaxLoan = maxLoan;
            for (int i = loanPeriod; i < 60; i++) {
                newMaxLoan = creditModifier * i;

                if (newMaxLoan >= 2000 &&
                    newMaxLoan <= 10000 &&
                    newMaxLoan >= loanAmount)
                {return new DecisionResult("positive", newMaxLoan);}
            }
            return new DecisionResult("negative", newMaxLoan);
        }
        // if requester max loan is over 10k
        if (maxLoan > 10000) {
            if (10000 >= loanAmount) {
                return new DecisionResult("positive", 10000);
            }
            return new DecisionResult("negative", 10000);
        }
        else {
            double creditScore = (double) (creditModifier / loanAmount) * loanPeriod;
            String decision = "";
            if (creditScore < 1) {
                decision = "negative";

            }
            else{
                decision = "positive";
            }
        }

    }
}
