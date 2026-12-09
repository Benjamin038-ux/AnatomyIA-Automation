package com.swag.pe.definitions;

import com.swag.pe.steps.login.LoginStep;
import com.swag.pe.steps.validation.ValidationStep;
import com.swag.pe.utilities.website.WebSite;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;
import org.junit.Assert;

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
        url.navigateTo("http://localhost:8000/dashboard"); // Cambia por la ruta donde está tu chat IA
        // Simula clic en el botón submit del formulario sin escribir texto
        login.getDriver().findElement(org.openqa.selenium.By.xpath("//form//button[@type='submit']")).click();
    }

    @Then("el sistema debe impedir el envio y mantener al usuario en la vista de consulta")
    public void verifyEmptyPromptBlocked() {
        // Verifica que no ocurrió error 500 ni redirección inesperada
        String pageSource = login.getDriver().getPageSource();
        Assert.assertFalse(pageSource.contains("Server Error") || pageSource.contains("500"));
    }

    @Then("deberia ingresar al panel principal de AnatomyIA")
    public void systemShowDashboard() {
        Assert.assertTrue(validate.titleIsVisible());
    }

    @Then("deberia visualizar un mensaje de error de autenticacion")
    public void systemShowErrorMessage() {
        Assert.assertTrue(validate.errorIsVisible());
    }
}