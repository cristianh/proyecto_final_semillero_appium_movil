package app.swaglabs.Questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;
import net.serenitybdd.screenplay.targets.Target;

public class ElementVisible implements Question<Boolean>{


    private final Target elemento;

    private ElementVisible(Target elemento) {
        this.elemento = elemento;
    }

    public static ElementVisible en(Target elemento) {
        return new ElementVisible(elemento);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return Visibility.of(this.elemento).viewedBy(actor).asBoolean();
    }
}
