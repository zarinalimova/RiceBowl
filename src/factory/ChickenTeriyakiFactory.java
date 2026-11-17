package factory;

import model.Bowl;
import model.ChickenTeriyakiBowl;

public class ChickenTeriyakiFactory implements BowlFactory {

    @Override
    public Bowl createBowl() {
        return new ChickenTeriyakiBowl();
    }
}
