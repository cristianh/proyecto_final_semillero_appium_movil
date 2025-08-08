package app.swaglabs.Task;

import app.swaglabs.Interactions.ScrollToEndInteraction;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static app.swaglabs.UI.CheckOutUI.BTN_FINISTH_CHECKOUT_PAGE;
import static app.swaglabs.UI.CheckOutUI.LBL_TITLE_PAGE_CHEKOUT_VIEW;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ConfirmCheckOutTask implements Task {


    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(LBL_TITLE_PAGE_CHEKOUT_VIEW, isVisible()).forNoMoreThan(10).seconds(),
                ScrollToEndInteraction.scrollDown(2),
                Click.on(BTN_FINISTH_CHECKOUT_PAGE)
        );
    }

    public static  ConfirmCheckOutTask confirm(){
        return instrumented(ConfirmCheckOutTask.class);
    }
}
