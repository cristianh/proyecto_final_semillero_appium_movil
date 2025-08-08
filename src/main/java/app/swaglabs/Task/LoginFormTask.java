package app.swaglabs.Task;

import app.swaglabs.Utils.Credenciales;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static app.swaglabs.UI.LoginUI.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class LoginFormTask implements Task {

    private  String username;

    private  String password;


    public LoginFormTask() {
        this.username = Credenciales.getUserName();
        this.password = Credenciales.getPassword();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(this.username).into(INPUT_USER_NAME),
                Enter.theValue(this.password).into(INPUT_PASSWORD),
                Click.on(BTN_LOGIN)
        );
    }

    public static LoginFormTask fillForm(){
        return instrumented(LoginFormTask.class);
    }
}
