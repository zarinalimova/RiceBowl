package decorator;

import model.Bowl;
import model.CustomizationCategory;

public class LargeSize extends BowlDecorator {

    private static final String LABEL = "Large size";
    private static final double PRICE = 3.00;

    public LargeSize(Bowl wrapped) {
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
