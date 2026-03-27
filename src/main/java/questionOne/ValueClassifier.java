package questionOne;

public class ValueClassifier {

    private static final int RARE_CASE_VALUE = -9999;
    private static final int LIMIT_VALUE = 10;

    public String classifyValue(int value) {
        if (value == RARE_CASE_VALUE) return "CASO RARO";
        if(value == LIMIT_VALUE) return "MÉDIO";
        if (value > LIMIT_VALUE) return "ALTO";
        return "BAIXO";
    }
}
