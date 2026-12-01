package steps;

import calculator.StringCalculator;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class StringCalculatorSteps {
    private final StringCalculator calculator = new StringCalculator();
    private String input;
    private int result;
    private Exception error;

    @Given("the input {string}")
    public void theInput(String input){
        this.input = input.replace("\\n","\n" );
    }
    @When("I calculate the sum")
    public void iCalculateTheSum(){
        try{
            result = calculator.add(input);
        } catch (IllegalArgumentException e) {
            error = e;
        }


    }
    @Then("the result is {int}")
    public void theResultIs(int expected){
        assertEquals(expected, result);
    }
    @Then("an error is raised with the message {string}")
    public void anErrorIsRaised(String message){
        assertNotNull(error);
        assertEquals(message, error.getMessage());
    }

}
