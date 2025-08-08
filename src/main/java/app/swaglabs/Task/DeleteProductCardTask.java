package app.swaglabs.Task;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static app.swaglabs.UI.CheckOutUI.BTN_REMOVE_ITEM_LIST;
import static app.swaglabs.UI.ListProductsUI.LBL_TITLE_PAGE_LIST_PRODUCTS_CARD;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class DeleteProductCardTask implements Task {

    private String elementItemList = "";

    public DeleteProductCardTask(String elementItemList) {
        this.elementItemList = elementItemList;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.remember("itemEliminado", this.elementItemList);
        actor.attemptsTo(
                //Esperamos que el boton este visible
                WaitUntil.the(LBL_TITLE_PAGE_LIST_PRODUCTS_CARD, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(BTN_REMOVE_ITEM_LIST.of(this.elementItemList))
        );
    }

    public static DeleteProductCardTask removeItemList(String itemElement){
        return instrumented(DeleteProductCardTask.class,itemElement);
    }
}
