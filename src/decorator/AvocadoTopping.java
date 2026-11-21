package decorator;

import model.Bowl;
import model.CustomizationCategory;

public class AvocadoTopping extends BowlDecorator {

    private static final String LABEL = "Avocado";
    private static final double PRICE = 1.50;

    public AvocadoTopping(Bowl wrapped) {
        super(wrapped, CustomizationCategory.TOPPING);
    }

    @Override
    public String getDescription() {
        return getWrapped().getDescription() + " + " + LABEL;
    }

    @Override
    public double getPrice() {
        return getWrapped().getPrice() + PRICE;
    }
}
