package stepDefinitions;

import app.swaglabs.Questions.ElementVisible;
import app.swaglabs.Task.AddProductsCardTask;
import cucumber.api.DataTable;
import cucumber.api.java.es.Cuando;
import cucumber.api.java.es.Entonces;
import net.serenitybdd.screenplay.actors.OnStage;

import java.util.List;

import static app.swaglabs.UI.ListProductsUI.LBL_TITLE_PAGE_LIST_PRODUCTS_CARD;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.CoreMatchers.is;

public class AgregarProductosCarritoStepsDefinition {


    @Cuando("^agregue productos al carrito de compras:$")
    public void agregueProductosAlCarritoDeCompras(DataTable productDescription) {
        List<String> productos = productDescription.asList(String.class);
        OnStage.theActorInTheSpotlight().attemptsTo(
                AddProductsCardTask.addProduct(productos)
        );
    }

    @Entonces("^visualizo todos los productos seleccionado en el carrito$")
    public void visualizoTodosLosProductosSeleccionadoEnElCarrito() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(
                    "El elemento no esta visible",
                    ElementVisible.en(LBL_TITLE_PAGE_LIST_PRODUCTS_CARD),
                    is(true))
        );
    }


}
