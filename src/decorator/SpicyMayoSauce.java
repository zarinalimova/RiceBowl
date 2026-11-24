package decorator;

import model.Bowl;
import model.CustomizationCategory;

public class SpicyMayoSauce extends BowlDecorator {

    private static final String LABEL = "Spicy mayo sauce";
    private static final double PRICE = 0.50;

    public SpicyMayoSauce(Bowl wrapped) {
        super(wrapped, CustomizationCategory.SAUCE);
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
