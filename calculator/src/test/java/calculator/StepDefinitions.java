package calculator;

import io.cucumber.java.en.*;
import static org.junit.jupiter.api.Assertions.*;

public class StepDefinitions {

    private Calculator calculator;
    private double result;
    private Exception thrownException;

    @Given("mam kalkulator")
    public void mamKalkulator() {
        calculator = new Calculator();
        thrownException = null;
    }

    @When("dodaję {double} i {double}")
    public void dodaje(double a, double b) {
        result = calculator.add(a, b);
    }

    @When("odejmuję {double} od {double}")
    public void odejmuje(double b, double a) {
        // "odejmuję b od a" => a - b
        result = calculator.subtract(a, b);
    }

    @When("mnożę {double} przez {double}")
    public void mnoze(double a, double b) {
        result = calculator.multiply(a, b);
    }

    @When("dzielę {double} przez {double}")
    public void dzieleParam(double a, double b) {
        try {
            result = calculator.divide(a, b);
        } catch (ArithmeticException e) {
            thrownException = e;
        }
    }

    @Then("wynik powinien wynosić {double}")
    public void wynikPowinienWynosic(double expected) {
        assertEquals(expected, result, 0.0001);
    }

    @Then("powinien zostać rzucony wyjątek ArithmeticException")
    public void wyjatek() {
        assertNotNull(thrownException, "Oczekiwano wyjątku ArithmeticException");
        assertInstanceOf(ArithmeticException.class, thrownException);
    }
}
