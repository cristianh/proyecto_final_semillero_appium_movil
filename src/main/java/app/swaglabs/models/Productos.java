package app.swaglabs.models;

import java.util.List;

public class Productos {

    public static List<String> productosSeleccionados;

    public static List<String> getProductosSeleccionados() {
        return productosSeleccionados;
    }

    public static void setProductosSeleccionados(List<String> productosSeleccionados) {
        Productos.productosSeleccionados = productosSeleccionados;
    }
}
