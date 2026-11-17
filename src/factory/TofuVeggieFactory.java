package factory;

import model.Bowl;
import model.TofuVeggieBowl;

public class TofuVeggieFactory implements BowlFactory {

    @Override
    public Bowl createBowl() {
        return new TofuVeggieBowl();
    }
}
