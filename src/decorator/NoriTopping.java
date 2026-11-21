package decorator;

import model.Bowl;
import model.CustomizationCategory;

public class NoriTopping extends BowlDecorator {

    private static final String LABEL = "Nori";
    private static final double PRICE = 0.50;

    public NoriTopping(Bowl wrapped) {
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
