package com.swag.pe.definitions;

import com.swag.pe.steps.login.LoginStep;
import com.swag.pe.steps.validation.ValidationStep;
import com.swag.pe.utilities.website.WebSite;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;
import org.junit.Assert;
import org.openqa.selenium.By;

public class LoginDef {

    @Steps(shared = true)
    WebSite url;

    @Steps(shared = true)
    LoginStep login;

    @Steps(shared = true)
    ValidationStep validate;

    @Given("el usuario abre la plataforma AnatomyIA")
    public void userNavigateTo() {
        url.navigateTo("http://localhost:8000/login");
    }

    @When("ingresa su correo {string} y contrasena {string}")
    public void userLoginWithCredentials(String email, String password) {
        login.typeEmail(email);
        login.typePassword(password);
        login.clickLogin();
    }

    @When("intenta enviar una consulta vacia al asistente IA")
    public void sendEmptyPromptToIA() {
    url.navigateTo("http://localhost:8000/dashboard");
    login.waitFor(1).seconds();
    java.util.List<org.openqa.selenium.WebElement> buttons = login.getDriver().findElements(By.xpath("//main//button"));
    if (!buttons.isEmpty()) {
        buttons.get(0).click();
        }
    }

    @Then("el sistema debe impedir el envio y mantener al usuario en la vista de consulta")
    public void verifyEmptyPromptBlocked() {
        String pageSource = login.getDriver().getPageSource();
        String currentUrl = login.getDriver().getCurrentUrl();
        Assert.assertFalse(pageSource.contains("500 | Server Error") || pageSource.contains("Whoops, something went wrong"));
        Assert.assertTrue(currentUrl.contains("/dashboard"));
    }

    @Then("deberia ingresar al panel principal de AnatomyIA")
    public void systemShowDashboard() {
        Assert.assertTrue(validate.titleIsVisible());
    }

    @Then("deberia visualizar un mensaje de error de autenticacion")
    public void systemShowErrorMessage() {
        Assert.assertTrue(validate.errorIsVisible());
    }

    @When("intenta navegar directamente a la ruta exclusiva de docente")
    public void studentTriesToAccessDocenteUrl() {
        url.navigateTo("http://localhost:8000/docente/retroalimentacion");
    }

    @Then("el sistema debe bloquear el acceso a la vista de docente")
    public void systemBlocksDocenteAccess() {
        Assert.assertTrue(validate.isDocenteAccessBlocked());
    }
}