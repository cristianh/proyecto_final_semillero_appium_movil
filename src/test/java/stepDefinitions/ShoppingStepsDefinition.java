package stepDefinitions;

import app.swaglabs.Questions.ElementVisible;
import app.swaglabs.Task.LoginFormTask;
import app.swaglabs.driver.AppiumAndroidDriver;
import cucumber.api.java.Before;
import cucumber.api.java.es.Cuando;
import cucumber.api.java.es.Dado;
import cucumber.api.java.es.Entonces;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static app.swaglabs.UI.HomeUI.LBL_TITLE_PAGE_HOME;
import static app.swaglabs.UI.LoginUI.LBL_TITLE_LOGIN_PAGE;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.hamcrest.CoreMatchers.is;

public class ShoppingStepsDefinition {

    @Before
    public void ConfigApp(){
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("Usuario").can(BrowseTheWeb.with(AppiumAndroidDriver.getDriver()));
    }

    @Dado("^que el usuario abre la aplicacion swaglaps$")
    public void queElUsuarioAbreLaAplicacionSwaglaps() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(LBL_TITLE_LOGIN_PAGE, isVisible()).forNoMoreThan(10).seconds()
        );
    }

    @Cuando("^ingrese el usuario y password$")
    public void ingreseElUsuarioYPassword() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                LoginFormTask.fillForm()
        );
    }

    @Entonces("^visualizo el titulo en el home$")
    public void visualizoElTituloEnElHome() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        "El elemento no esta visible",
                        ElementVisible.en(LBL_TITLE_PAGE_HOME),
                        is(true))
        );
    }
}
