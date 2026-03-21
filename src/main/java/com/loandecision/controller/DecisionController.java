package com.loandecision.controller;

import com.loandecision.model.DecisionRequest;
import com.loandecision.model.DecisionResult;
import com.loandecision.service.DecisionEngine;
import com.loandecision.data.MockDatabase;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class DecisionController {
    private final DecisionEngine decisionEngine = new DecisionEngine();
    private final MockDatabase mockDatabase = new MockDatabase();

    @PostMapping("/decision")
    public DecisionResult getDecision(@RequestBody DecisionRequest request){
        if (mockDatabase.hasDebt(request.getPersonalCode())){
            return new DecisionResult("negative", 0, 0);
        }
        return decisionEngine.decision(
                mockDatabase.getCreditModifier(request.getPersonalCode()),
                request.getLoanAmount(),
                request.getLoanPeriod());
    }

}
