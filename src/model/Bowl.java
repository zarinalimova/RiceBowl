package model;

/**
 * A rice bowl, either a plain base bowl or a bowl wrapped by decorators.
 */
public interface Bowl {

    /**
     * Returns a text description of the bowl and all its customizations.
     *
     * @return the description
     */
    String getDescription();

    /**
     * Returns the total price of the bowl including all customizations.
     *
     * @return the price
     */
    double getPrice();

    /**
     * Checks whether the bowl has a customization of the given category.
     * Returns true if this bowl, or any decorator wrapped inside it, has that category.
     *
     * @param category the category to look for
     * @return true if the category is present
     */
    boolean hasCategory(CustomizationCategory category);
}
