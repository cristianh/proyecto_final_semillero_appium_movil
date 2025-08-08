package app.swaglabs.UI;

import net.serenitybdd.screenplay.targets.Target;

public class CheckOutUI {


    //Title check products list checkout
    public static final Target LBL_TITLE_PAGE_CHEKOUT_VIEW =  Target.the("Label title checkout page view").locatedBy("//android.widget.TextView[contains(@text,'CHECKOUT: OVERVIEW')] ");

    //Button delete product list
    public static final Target BTN_REMOVE_ITEM_LIST =  Target.the("Button remove item {0} list").locatedBy("(//android.widget.TextView[@text='{0}']/../../android.view.ViewGroup)[4]/android.view.ViewGroup[@content-desc='test-REMOVE']");

    //Input First Name
    public static final Target INPUT_FIST_NAME_CHECKOUT =  Target.the("Input first name checkout").locatedBy("(//android.widget.EditText)[1]");

    //Input Last Name
    public static final Target INPUT_LAST_NAME_CHECKOUT =  Target.the("Input last name checkout").locatedBy("(//android.widget.EditText)[2]");

    //Input Zip/Postal Code
    public static final Target INPUT_ZIP_CODE_CHECKOUT =  Target.the("Input zip/code checkout").locatedBy("(//android.widget.EditText)[3]");

    //Button Continuar
    public static final Target BTN_CONTINUE_CHECKOUT_PAGE =  Target.the("Button continue checkout").locatedBy("//android.view.ViewGroup[contains(@content-desc,'test-CONTINUE')]");

    //Button Finalizar
    public static final Target BTN_FINISTH_CHECKOUT_PAGE =  Target.the("Button finish checkout").locatedBy(" //android.view.ViewGroup[contains(@content-desc,'test-FINISH')]");

    //Title check products list checkout
    public static final Target LBL_FINISH_MESSAGE_CHECKOUT =  Target.the("Label title finish checkout").locatedBy("(//android.widget.TextView)[3]");
}
