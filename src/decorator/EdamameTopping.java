package decorator;

import model.Bowl;
import model.CustomizationCategory;

public class EdamameTopping extends BowlDecorator {

    private static final String LABEL = "Edamame";
    private static final double PRICE = 1.00;

    public EdamameTopping(Bowl wrapped) {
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
