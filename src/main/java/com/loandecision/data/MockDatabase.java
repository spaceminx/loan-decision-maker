package com.loandecision.data;

public class MockDatabase {
    public boolean hasDebt(String personalCode){
        return personalCode.equals("49002010965");
    }

    public int getCreditModifier(String personalCode){
        switch (personalCode){
            case "49002010976":
                return 100;
            case "49002010987":
                return 300;
            case "49002010998":
                return 1000;
            default:
                return 0;
        }
    }
}
