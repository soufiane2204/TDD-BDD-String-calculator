package calculator;

public class StringCalculator {

    private static final String DELIMITERS = "[,\n]";
    private static final String NEGATIVE_NOT_ALLOWED = "Negatives not allowed: ";

    public int add(String numbers){
        if (numbers.isEmpty()){
            return 0;
        }

        int sum = 0;

        for (String number : numbers.split(DELIMITERS)){
            sum += parsePositive(number);
        }

        return sum;
    }

    private int parsePositive(String number) {
        int value = Integer.parseInt(number);
        if (value < 0){
            throw new IllegalArgumentException(NEGATIVE_NOT_ALLOWED + number);
        }
        return value;
    }
}
