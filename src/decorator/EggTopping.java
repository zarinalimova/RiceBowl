package decorator;

import model.Bowl;
import model.CustomizationCategory;

public class EggTopping extends BowlDecorator {

    private static final String LABEL = "Egg";
    private static final double PRICE = 1.00;

    public EggTopping(Bowl wrapped) {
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
