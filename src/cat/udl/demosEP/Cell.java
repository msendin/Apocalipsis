package cat.udl.demosEP;

import cat.udl.demosEP.random.RandomIntf;
import cat.udl.demosEP.utils.State;

import static cat.udl.demosEP.utils.Constants.PBURN;
import static cat.udl.demosEP.utils.Constants.PGROWTH;
import static cat.udl.demosEP.utils.State.BURNING;
import static cat.udl.demosEP.utils.State.EMPTY;
import static cat.udl.demosEP.utils.State.TREE;

class Cell {
    private State state;
    private RandomIntf random;

    Cell() {
        state = EMPTY;
    }

    void setRandom(RandomIntf rd) {
        random = rd;
    }

    void step(boolean hasBurningNeighbour) {
        double pb = random.nextPBURN();
        double pg = random.nextPGROWTH();

        if (state == EMPTY) {
            if (pg == PGROWTH)
                state = TREE;
        }
        else if (state == BURNING)
            state = EMPTY;
        else if (state == TREE) {
            if (pb == PBURN || hasBurningNeighbour)
                state = BURNING;
        }
    }

    State getState() {
        return state;
    }

    boolean isBurning() {
        return (state == BURNING);
    }

    boolean isEmpty() {
        return (state == EMPTY);
    }

    boolean hasTree() {
        return (state == TREE);
    }
}
