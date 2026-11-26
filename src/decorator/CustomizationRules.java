package decorator;

import model.Bowl;
import model.CustomizationCategory;

/**
 * Rules for customizations: a bowl can have only one sauce and one size.
 */
public final class CustomizationRules {

    private CustomizationRules() {
    }

    /**
     * Checks whether a customization of the given category can be added to the bowl.
     * Toppings are always allowed; a sauce or a size only if the bowl has none yet.
     */
    public static boolean canApply(Bowl bowl, CustomizationCategory category) {
        if (bowl == null || category == null) {
            return true;
        }
        if (category == CustomizationCategory.SAUCE || category == CustomizationCategory.SIZE) {
            return !bowl.hasCategory(category);
        }
        return true;
    }

    /**
     * Returns a polite message for a rejected customization, or an empty string if none is needed.
     */
    public static String getRejectionMessage(CustomizationCategory category) {
        if (category == CustomizationCategory.SAUCE) {
            return "You have already chosen a sauce. Please undo it first to pick another one.";
        }
        if (category == CustomizationCategory.SIZE) {
            return "You have already chosen a size. Please undo it first to pick another one.";
        }
        return "";
    }
}
