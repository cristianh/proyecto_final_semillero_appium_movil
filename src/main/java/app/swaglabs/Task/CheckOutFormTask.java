package app.swaglabs.Task;

import app.swaglabs.Utils.LeerCVS;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import java.util.List;

import static app.swaglabs.UI.CheckOutUI.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class CheckOutFormTask implements Task {

    private List<String[]> datos;

    public CheckOutFormTask() {
        String propFilePath = System.getProperty("user.dir") + "/src/test/resources/datos/data.csv";
        datos = LeerCVS.leerCSV(propFilePath);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String[] fila = datos.get(0); // primera fila del archivo CSV

        actor.attemptsTo(
                Enter.theValue(fila[0]).into(INPUT_FIST_NAME_CHECKOUT),
                Enter.theValue(fila[1]).into(INPUT_LAST_NAME_CHECKOUT),
                Enter.theValue(fila[2]).into(INPUT_ZIP_CODE_CHECKOUT),
                Click.on(BTN_CONTINUE_CHECKOUT_PAGE)
        );
    }

    public static CheckOutFormTask fillForm(){
        return instrumented(CheckOutFormTask.class);
    }
}
