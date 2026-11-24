package decorator;

import model.Bowl;
import model.CustomizationCategory;

public class TeriyakiSauce extends BowlDecorator {

    private static final String LABEL = "Teriyaki sauce";
    private static final double PRICE = 0.40;

    public TeriyakiSauce(Bowl wrapped) {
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
