package com.nttdata.stepDefinitions;

import com.nttdata.pages.HomePage;
import com.nttdata.questions.AlertaQuestion;
import com.nttdata.questions.LoginQuestion;
import com.nttdata.tasks.IniciarSesion;
import com.nttdata.tasks.RegistrarCompra;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.Alert;

import java.time.Duration;

import static net.serenitybdd.screenplay.EventualConsequence.eventually;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.hamcrest.Matchers.equalTo;

public class iniciarSesionStepDefinition {
    @And("selecciona el item Log in para el registro de usuario")
    public void seleccionaElItemLogInParaElRegistroDeUsuario() {
        theActorInTheSpotlight().attemptsTo(Click.on(HomePage.ITM_LOG_IN));
    }

    @When("se logea ingresando nombre de usuario {string}  y contrasenia {string}")
    public void seLogeaIngresandoNombreDeUsuarioYContrasenia(String username, String contrasenia) {
        theActorInTheSpotlight().attemptsTo(IniciarSesion.withData(username, contrasenia));
    }

    @Then("se inicia sesión de manera exitosa")
    public void seIniciaSesiónDeManeraExitosa() throws InterruptedException {
        Thread.sleep(5000);

    }

    @And("selecciona el celular")
    public void seleccionaElCelular() {
        theActorInTheSpotlight().attemptsTo(Click.on(HomePage.IMG_CELULAR));
    }

    @When("lo agrega el carrito")
    public void seAgregaElCarrito() throws InterruptedException {
        theActorInTheSpotlight().attemptsTo(Click.on(HomePage.ITM_ADD_CART));
        theActorInTheSpotlight().should(
                seeThat(AlertaQuestion.texto(), equalTo("Product added"))
        );
    }

    @Then("el celular esta en el carrito")
    public void elCelularEstaEnElCarrito() throws InterruptedException {
        Thread.sleep(5000);
    }

    @And("pausa para inspección")
    public void pausaParaInspeccion() throws InterruptedException {
        Thread.sleep(10000);
    }

    @Given("el actor este logeado")
    public void elActorEsteLogeado() throws InterruptedException {
        Thread.sleep(5000);
    }

    @And("selecciona el item cart para ordenar")
    public void seleccionaElItemCartParaOrdenar() {
        theActorInTheSpotlight().attemptsTo(Click.on(HomePage.ITM_CART));
    }

    @And("selecciona el lugar para ordenar")
    public void seleccionaElLugarParaOrdenar() {
        theActorInTheSpotlight().attemptsTo(Click.on(HomePage.ITM_PLACE_ORDER));
    }

    @When("se ingresa name {string} country {string} city {string} credit card {string} month {string} year {string}")
    public void seIngresaNameCountryCityCreditCardMonthYear(String name, String country, String city, String creditCard, String month, String year) {
        theActorInTheSpotlight().attemptsTo(RegistrarCompra.withData(name, country, city, creditCard, month, year));
    }

    @Then("se realizo la compra")
    public void seRealizoLaCompra() {
        theActorInTheSpotlight().attemptsTo(Click.on(HomePage.ITM_OK));
    }

    @And("el actor se dirige al carrito para verificar que todo esté vacío")
    public void elActorSeDirigeAlCarritoParaVerificarQueTodoEstéVacío() {
        theActorInTheSpotlight().attemptsTo(Click.on(HomePage.ITM_CART));
    }
}
