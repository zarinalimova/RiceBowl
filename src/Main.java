import factory.BeefBulgogiFactory;
import factory.BowlFactory;
import factory.ChickenTeriyakiFactory;
import factory.TofuVeggieFactory;
import model.Bowl;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        // Temporary check, to be replaced by the menu
        List<BowlFactory> factories = new ArrayList<>();
        factories.add(new ChickenTeriyakiFactory());
        factories.add(new BeefBulgogiFactory());
        factories.add(new TofuVeggieFactory());

        for (BowlFactory factory : factories) {
            Bowl bowl = factory.createBowl();
            System.out.println(bowl.getDescription()
                    + " - " + String.format(Locale.US, "$%.2f", bowl.getPrice()));
        }
    }
}
