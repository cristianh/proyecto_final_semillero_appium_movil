package app.swaglabs.UI;

import net.serenitybdd.screenplay.targets.Target;

public class HomeUI {

    //Title page login
    public static final Target LBL_TITLE_PAGE_HOME =  Target.the("Label title home").locatedBy("//android.widget.TextView[@text='PRODUCTS']");

    //Button ADD_CARD
    public static final Target BTN_ADD_CARD_PRODUCT =  Target.the("Button add product").locatedBy("//android.view.ViewGroup[@content-desc='test-ADD TO CART']");

    //Label Product
    public static final Target LBL_PRODUCT_DESCRIPTION =  Target.the("Lbl product {0}").locatedBy("//android.widget.TextView[@content-desc='test-Item title' and contains(@text,'{0}')]");

    //Button Back List products
    public static final Target BTN_BACK_PRODUCTS =  Target.the("Button back product").locatedBy("//android.view.ViewGroup[@content-desc='test-BACK TO PRODUCTS']");

    //Button CARD
    public static final Target BTN_CARD =  Target.the("Button card").locatedBy(" //android.view.ViewGroup[@content-desc='test-Cart']");

    //Button change view list productos:
    public static final Target BTN_CHANGE_VIEW_LIST =  Target.the("Button change list products view").locatedBy("//android.view.ViewGroup[@content-desc='test-Toggle']/android.widget.ImageView");

}

