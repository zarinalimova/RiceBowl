package factory;

import model.BeefBulgogiBowl;
import model.Bowl;

public class BeefBulgogiFactory implements BowlFactory {

    @Override
    public Bowl createBowl() {
        return new BeefBulgogiBowl();
    }
}
