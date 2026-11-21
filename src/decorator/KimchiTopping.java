package decorator;

import model.Bowl;
import model.CustomizationCategory;

public class KimchiTopping extends BowlDecorator {

    private static final String LABEL = "Kimchi";
    private static final double PRICE = 0.80;

    public KimchiTopping(Bowl wrapped) {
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
