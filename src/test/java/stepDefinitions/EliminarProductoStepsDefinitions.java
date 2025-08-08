package stepDefinitions;

import app.swaglabs.Questions.ElementVisible;
import app.swaglabs.Task.DeleteProductCardTask;
import app.swaglabs.Utils.Exceptions;
import cucumber.api.java.es.Cuando;
import cucumber.api.java.es.Dado;
import cucumber.api.java.es.Entonces;
import net.serenitybdd.screenplay.actors.OnStage;

import static app.swaglabs.UI.HomeUI.LBL_TITLE_PAGE_HOME;
import static app.swaglabs.UI.ListProductsUI.LBL_TITLE_PRODUCT;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.CoreMatchers.is;

public class EliminarProductoStepsDefinitions {
    //Eliminar
    @Dado("^que el usuario esta en la pagina de la lista de productos del carrito$")
    public void queElUsuarioEstaEnLaPaginaDeLaListaDeProductosDelCarrito() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        "El elemento esta visible",
                        ElementVisible.en(LBL_TITLE_PAGE_HOME),
                        is(true))
        );
    }

    @Cuando("^elimine \"([^\"]*)\" de la lista$")
    public void elimineDeLaLista(String elemento) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                DeleteProductCardTask.removeItemList(elemento)
        );
    }

    @Entonces("^no se debe visualizar el producto en la lista del carrito$")
    public void noSeDebeVisualizarElProductoEnLaListaDelCarrito() {

        String itemDelete = OnStage.theActorInTheSpotlight().recall("itemEliminado");


        OnStage.theActorInTheSpotlight().should(
                seeThat("El elemento " + itemDelete + " no esta visible", ElementVisible.en(LBL_TITLE_PRODUCT.of(itemDelete)), is(false)).orComplainWith(Exceptions.class,"El elemento " + itemDelete + " no esta visible")
        );
    }
}
