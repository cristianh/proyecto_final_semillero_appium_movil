package app.swaglabs.Questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

public class ElementTextVisible implements Question<String> {

    private Target element;

    public ElementTextVisible(Target element) {
        this.element = element;
    }


    @Override
    public String answeredBy(Actor actor) {
        return element.resolveFor(actor).getText();
    }

    public static ElementTextVisible withText(Target element) {
        return new ElementTextVisible(element);
    }
}
