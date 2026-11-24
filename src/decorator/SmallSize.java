package decorator;

import model.Bowl;
import model.CustomizationCategory;

public class SmallSize extends BowlDecorator {

    private static final String LABEL = "Small size";
    private static final double PRICE = 0.00;

    public SmallSize(Bowl wrapped) {
        super(wrapped, CustomizationCategory.SIZE);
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
