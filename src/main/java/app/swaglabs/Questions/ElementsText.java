package app.swaglabs.Questions;

import io.appium.java_client.MobileBy;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;


import java.util.List;
import java.util.stream.Collectors;

import static app.swaglabs.UI.ListProductsUI.LBL_TITLES_PORDUCTS_IN_LIST;


public class ElementsText implements Question<List<String>> {

    @Override
    public List<String> answeredBy(Actor actor) {
        return LBL_TITLES_PORDUCTS_IN_LIST.resolveAllFor(actor)
                .stream()
                .map(element -> element.getText())
                .collect(Collectors.toList());
    }

    public static ElementsText values() {
        return new ElementsText();
    }
}
