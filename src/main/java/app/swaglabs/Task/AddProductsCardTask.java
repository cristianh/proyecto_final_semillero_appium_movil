package app.swaglabs.Task;

import app.swaglabs.Interactions.ScrollToEndInteraction;
import app.swaglabs.models.Productos;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.util.List;

import static app.swaglabs.UI.HomeUI.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AddProductsCardTask implements Task {

    private int countProductsSelect;
    private List<String> productsList;


    public AddProductsCardTask(List<String> productsList) {
        this.productsList = productsList;
    }



    @Override
    public <T extends Actor> void performAs(T actor) {

        //Guardamos los productos seleccionados
        Productos.setProductosSeleccionados(productsList);

        int contador = 0;

        for (String item : productsList) {
                actor.attemptsTo(
                        //Esperamos que el boton este visible
                        WaitUntil.the(LBL_PRODUCT_DESCRIPTION.of(productsList.get(contador)), isVisible()).forNoMoreThan(10).seconds(),
                        Click.on(LBL_PRODUCT_DESCRIPTION.of(productsList.get(contador))),
                        ScrollToEndInteraction.scrollDown(1),
                        Click.on(BTN_ADD_CARD_PRODUCT),
                        Click.on(BTN_BACK_PRODUCTS)
                );
            contador++;
        }

        actor.attemptsTo(
                Click.on(BTN_CARD)
        );
    }

    public static AddProductsCardTask addProduct(List<String> listProducts){
        return instrumented(AddProductsCardTask.class,listProducts);
    }
}
