package stepDefinitions;

import app.swaglabs.Interactions.ScrollToEndInteraction;
import app.swaglabs.Questions.ElementTextVisible;
import app.swaglabs.Questions.ElementVisible;
import app.swaglabs.Questions.ElementsText;
import app.swaglabs.Task.CheckOutFormTask;
import app.swaglabs.Task.ConfirmCheckOutTask;
import app.swaglabs.Utils.Exceptions;
import app.swaglabs.models.Productos;
import cucumber.api.java.es.Cuando;
import cucumber.api.java.es.Entonces;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.util.Collection;
import java.util.List;

import static app.swaglabs.UI.CheckOutUI.*;
import static app.swaglabs.UI.ListProductsUI.BTN_CHECKOUT;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.codehaus.groovy.runtime.DefaultGroovyMethods.containsAll;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.equalTo;

public class CheckOutProductosStepsDefinitions {

    @Cuando("^ingrese a la pagina de checkout$")
    public void ingreseALaPaginaDeCheckout() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                ScrollToEndInteraction.scrollDown(1),
                Click.on(BTN_CHECKOUT)
        );
    }

    @Cuando("^ingrese la información personal$")
    public void ingreseLaInformaciónPersonal() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                CheckOutFormTask.fillForm()
        );
    }

    @Cuando("^valide los productos seleccionados$")
    public void valideLosProductosSeleccionados() {

        List<String> elementosSeleccionados = Productos.getProductosSeleccionados();

        OnStage.theActorInTheSpotlight().should(
                //Validamos que estemos en la lista final de productos del checkout
                seeThat("las listas de textos", ElementsText.values(), containsInAnyOrder(elementosSeleccionados.toArray()))
        );

        OnStage.theActorInTheSpotlight().attemptsTo(
                ConfirmCheckOutTask.confirm()
        );


    }

    @Entonces("^se debe visializar el mensaje \"([^\"]*)\" la pantalla de confirmación del pedido$")
    public void seDebeVisializarElMensajeLaPantallaDeConfirmaciónDelPedido(String menssage) {
        OnStage.theActorInTheSpotlight().should(
                seeThat("El elemento LBL_FINISH_MESSAGE_CHECKOUT esta visible", ElementVisible.en(LBL_FINISH_MESSAGE_CHECKOUT), is(true)).orComplainWith(Exceptions.class,"El elmento LBL_FINISH_MESSAGE_CHECKOUT no esta visible"),
                seeThat(ElementTextVisible.withText(LBL_FINISH_MESSAGE_CHECKOUT), equalTo(menssage))
        );
    }
}
