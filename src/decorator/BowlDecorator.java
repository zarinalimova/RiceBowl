package decorator;

import model.Bowl;
import model.CustomizationCategory;

/**
 * Base class for all decorators that add a customization to a bowl.
 */
public abstract class BowlDecorator implements Bowl {

    private final Bowl wrapped;
    private final CustomizationCategory category;

    protected BowlDecorator(Bowl wrapped, CustomizationCategory category) {
        this.wrapped = wrapped;
        this.category = category;
    }

    protected Bowl getWrapped() {
        return wrapped;
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription();
    }

    @Override
    public double getPrice() {
        return wrapped.getPrice();
    }

    @Override
    public boolean hasCategory(CustomizationCategory c) {
        return category == c || wrapped.hasCategory(c);
    }
}
