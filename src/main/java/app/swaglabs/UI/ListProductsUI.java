package app.swaglabs.UI;

import net.serenitybdd.screenplay.targets.Target;

public class ListProductsUI {

    //LABEL TITLE LIST CARDS PRODUCTS
    public static final Target LBL_TITLE_PAGE_LIST_PRODUCTS_CARD =  Target.the("Label title card list").locatedBy("//android.widget.TextView[contains(@text,'YOUR CART')]");

    //Button CHECKOUT
    public static final Target BTN_CHECKOUT =  Target.the("Button checkout").locatedBy("//android.view.ViewGroup[contains(@content-desc, 'CHECKOUT')]");

    //LABEL TITLES PRODUCTS LIST CARD SHOPPING
    public static final Target LBL_TITLES_PORDUCTS_IN_LIST =  Target.the("Labels list items in card shopping").locatedBy("(//android.view.ViewGroup[@content-desc='test-Item'])/android.view.ViewGroup[@content-desc='test-Description']/android.widget.TextView[1]");


    //LABEL ITEM INVISIBLE LIST
    public static final Target LBL_TITLE_PRODUCT =  Target.the("Label list items invisible").locatedBy("//android.widget.TextView[@text='{0}']");

}
