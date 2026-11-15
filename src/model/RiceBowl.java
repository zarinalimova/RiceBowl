package model;

/**
 * Base class for all plain rice bowls, before any customization.
 */
public abstract class RiceBowl implements Bowl {

    private final String name;
    private final double basePrice;

    protected RiceBowl(String name, double basePrice) {
        this.name = name;
        this.basePrice = basePrice;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    @Override
    public String getDescription() {
        return name;
    }

    @Override
    public double getPrice() {
        return basePrice;
    }

    @Override
    public boolean hasCategory(CustomizationCategory category) {
        return false;
    }
}
