package data;

public class MockDatabase {
    public boolean hasDebt(String personal_code){
        return personal_code.equals("49002010965");
    }

    public int creditModifier(String personal_code){
        switch (personal_code){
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
