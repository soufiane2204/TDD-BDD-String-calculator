import calculator.StringCalculator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class StringCalculatorTest {
    private final StringCalculator calculator = new StringCalculator();
    @Test
    void shouldReturnZero_whenInputIsEmpty() {
        int result = calculator.add("");

        assertEquals(0, result);
    }
    @Test
    void shouldReturnNumber_whenInputHasOneNumber() {
        int result = calculator.add("1");

        assertEquals(1, result);
    }
    @Test
    void shouldReturnSum_whenInputHasTwoNumbers() {
        int result = calculator.add("1,2");

        assertEquals(3, result);
    }
    @Test
    void shouldReturnSum_whenInputHasManyNumbers() {
        int result = calculator.add("1,2,3");

        assertEquals(6, result);
    }
    @Test
    void shouldReturnSum_whenNumbersAreSeparatedByNewLine(){
        int result = calculator.add("1\n2,3");

        assertEquals(6, result);
    }
    @Test
    void shouldThrowException_whenInputHasNegativeNumber(){
        IllegalArgumentException  exception =
                assertThrows(IllegalArgumentException.class,
                        () -> calculator.add("1,-2")
                );

        assertEquals("Negatives not allowed: -2", exception.getMessage());

    }

}
