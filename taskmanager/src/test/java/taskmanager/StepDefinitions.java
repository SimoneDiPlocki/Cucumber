package taskmanager;

import io.cucumber.java.en.*;
import static org.junit.jupiter.api.Assertions.*;

public class StepDefinitions {

    private TaskManager taskManager;

    @Given("lista zadań jest pusta")
    public void listaZadanJestPusta() {
        taskManager = new TaskManager();
    }

    @Given("dodałem zadanie {string}")
    public void dadalemZadanie(String title) {
        taskManager.addTask(title);
    }

    @When("dodaję zadanie {string}")
    public void dodajeZadanie(String title) {
        taskManager.addTask(title);
    }

    @When("oznaczam {string} jako complete")
    public void oznaczamJakoComplete(String title) {
        taskManager.markComplete(title);
    }

    @When("usuwam {string} z listy")
    public void usuwarZListy(String title) {
        taskManager.removeTask(title);
    }

    @Then("lista zadań powinna zawierać {string}")
    public void listaZadanPowinnazawierac(String title) {
        assertTrue(taskManager.contains(title),
                "Lista zadań powinna zawierać: " + title);
    }

    @Then("lista zadań nie powinna zawierać {string}")
    public void listaZadanNiePowinnazawierac(String title) {
        assertFalse(taskManager.contains(title),
                "Lista zadań nie powinna zawierać: " + title);
    }

    @Then("zadanie {string} powinno być complete")
    public void zadaniePowinnoBycComplete(String title) {
        assertTrue(taskManager.getCompleteTasks().stream()
                        .anyMatch(t -> t.getTitle().equals(title)),
                "Zadanie powinno być complete: " + title);
    }

    @Then("zadanie {string} powinno być incomplete")
    public void zadaniePowinnoBycIncomplete(String title) {
        assertTrue(taskManager.getIncompleteTasks().stream()
                        .anyMatch(t -> t.getTitle().equals(title)),
                "Zadanie powinno być incomplete: " + title);
    }

    @Then("lista zadań complete powinna zawierać {string}")
    public void listaCompletePowinnazawierac(String title) {
        assertTrue(taskManager.getCompleteTasks().stream()
                        .anyMatch(t -> t.getTitle().equals(title)),
                "Lista complete powinna zawierać: " + title);
    }

    @Then("lista zadań incomplete powinna zawierać {string}")
    public void listaIncompletePowinnazawierac(String title) {
        assertTrue(taskManager.getIncompleteTasks().stream()
                        .anyMatch(t -> t.getTitle().equals(title)),
                "Lista incomplete powinna zawierać: " + title);
    }
}
