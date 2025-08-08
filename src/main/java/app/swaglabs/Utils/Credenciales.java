package app.swaglabs.Utils;

import net.serenitybdd.core.environment.ConfiguredEnvironment;
import net.thucydides.core.util.EnvironmentVariables;

public class Credenciales {
    private static final EnvironmentVariables environmentVariables = ConfiguredEnvironment.getEnvironmentVariables();

    public static String getUserName() {
        return environmentVariables.getProperty("serenity.credentials.username");
    }

    public static String getPassword() {
        return environmentVariables.getProperty("serenity.credentials.password");
    }
}
