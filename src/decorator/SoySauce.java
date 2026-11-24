package decorator;

import model.Bowl;
import model.CustomizationCategory;

public class SoySauce extends BowlDecorator {

    private static final String LABEL = "Soy sauce";
    private static final double PRICE = 0.30;

    public SoySauce(Bowl wrapped) {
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
