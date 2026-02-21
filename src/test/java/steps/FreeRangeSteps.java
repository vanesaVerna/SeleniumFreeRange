package steps;

//import java.time.Duration;
//import java.util.List;
//import java.util.Arrays;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.Assert;
//import pages.BasePage;
import io.cucumber.java.en.*;
import pages.PaginaCursos;
import pages.PaginaFundamentosTesting;
import pages.PaginaPrincipal;
import pages.PaginaRegistro;
import org.testng.asserts.SoftAssert;

public class FreeRangeSteps {

    PaginaPrincipal landingPage = new PaginaPrincipal();
    PaginaCursos cursosPage = new PaginaCursos();
    PaginaFundamentosTesting fundamentosPage = new PaginaFundamentosTesting();
    PaginaRegistro registro = new PaginaRegistro();
    SoftAssert soft = new SoftAssert();

    @Given("I navigate to www.freerangetesters.com")
    public void iNavigateToFRT() {
        landingPage.navigateToFreeRangeTesters();
    }

    @When("I go to {word} using the navigation bar")
    public void navigationBarUse(String section) {
        landingPage.clickOnSectionNavigationBar(section);
    }

    /*@When("^(?:I|The user|The client|) selects? Elegir Plan$")
    @When("I select Elegir Plan")
    public void selectElegirPlan() {
        WebDriverWait wait = new WebDriverWait(BasePage.getDriver(), Duration.ofSeconds(15));
        WebElement elegirPlanButton = wait.until(
        ExpectedConditions.elementToBeClickable(By.xpath(landingPage.getElegirPlanButton())));
        elegirPlanButton.click();
    }*/

    /*@And("^(?:I|The user|The client|) selects? Introducción al Testing$")
    @And("I select Introducción al Testing")
    public void navigateToIntro() {
        cursosPage.clickIntroduccionTestingLink();
        fundamentosPage.clickIntroduccionTestingLink();
    }*/

    /*@Then("I can validate the options in the checkout page")
    public void validateCheckoutPlans() {
        List<String> lista = registro.returnPlanDropdownValues();
        List<String> listaEsperada = Arrays.asList(
            "Academia: $16.99 / mes • 11 productos",
            "Academia: $176 / año • 11 productos",
            "Free: Gratis • 1 producto"
        );
        Assert.assertEquals(listaEsperada, lista);
    }*/

    /*public void Ejemplo(){
        String palabraEsperada = "pepe";
        String palabraEncontrada = "pepa";

        Assert.assertEquals(palabraEsperada, palabraEncontrada, "El título de la página no es el esperado.");

        Assert.assertNotEquals(palabraEsperada, palabraEncontrada, "El título de la página no debería ser este.");

        Assert.assertTrue(palabraEncontrada.contains(palabraEsperada));

        Assert.assertFalse(palabraEncontrada.contains(palabraEsperada));
    }*/

    /*public void Ejemplulis() {
        String palabraEsperada = "Pepe";
        String palabraEncontrada = "Papa";
        //Soft Assertions: No detienen la ejecución al fallar. Ideal para verificar muchas cosas pequeñas a la vez.
        soft.assertEquals(palabraEsperada, palabraEncontrada);
        soft.assertTrue(palabraEncontrada.contains(palabraEsperada));
        soft.assertNotEquals(palabraEncontrada,palabraEsperada);
        soft.assertAll();
    }*/
}
