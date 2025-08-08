package app.swaglabs.Interactions;

import io.appium.java_client.MobileBy;
import io.appium.java_client.MobileDriver;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.thucydides.core.webdriver.ThucydidesWebDriverSupport;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class ScrollToEndInteraction implements Interaction {

    private final int maxSwipes;

    public ScrollToEndInteraction(int maxSwipes) {
        this.maxSwipes = maxSwipes;
    }

    public static ScrollToEndInteraction scrollDown(int maxSwipes) {
        return instrumented(ScrollToEndInteraction.class, maxSwipes);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        MobileDriver<?> driver = (MobileDriver<?>) ThucydidesWebDriverSupport.getDriver();

        driver.findElement(MobileBy.AndroidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollToEnd(" + maxSwipes + ")"
        ));
    }
}
