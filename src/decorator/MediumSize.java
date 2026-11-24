package decorator;

import model.Bowl;
import model.CustomizationCategory;

public class MediumSize extends BowlDecorator {

    private static final String LABEL = "Medium size";
    private static final double PRICE = 1.50;

    public MediumSize(Bowl wrapped) {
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
