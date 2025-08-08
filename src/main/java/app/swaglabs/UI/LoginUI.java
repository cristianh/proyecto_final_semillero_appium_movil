package app.swaglabs.UI;

import net.serenitybdd.screenplay.targets.Target;

public class LoginUI {

    //Lable title
    public static final Target LBL_TITLE_LOGIN_PAGE =  Target.the("Label login page").locatedBy("//android.widget.ScrollView[@content-desc='test-Login']/android.view.ViewGroup/android.widget.ImageView[1]");

    //Input UsearName
    public static final Target INPUT_USER_NAME =  Target.the("Input Username").locatedBy("//android.widget.EditText[@content-desc='test-Username']");
    //Input Password
    public static final Target INPUT_PASSWORD =  Target.the("Input Password").locatedBy("//android.widget.EditText[@content-desc='test-Password']");
    //Btn Login
    public static final Target BTN_LOGIN =  Target.the("Btn Login").locatedBy("//android.view.ViewGroup[@content-desc='test-LOGIN']");
}
