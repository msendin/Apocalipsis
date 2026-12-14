package cat.udl.demosEP;

import cat.udl.demosEP.random.RandomIntf;
import cat.udl.demosEP.utils.State;

import static cat.udl.demosEP.utils.Constants.*;
import static cat.udl.demosEP.utils.State.*;

class Cell {
    private State state;
    private int nDaysInf;
    private RandomIntf random;

    Cell() {
        state = SUSCEPTIBLE;
        nDaysInf = 0;
    }

    void setRandom(RandomIntf rd) {
        random = rd;
    }

    void step(boolean hasInfectedNeighbour) {
        double pi = random.nextPINFECT();

        if (state == SUSCEPTIBLE) {
            if (pi == PINFECT || hasInfectedNeighbour) {
                state = INFECTED;
                nDaysInf++;
            }
        }
        else if (state == INFECTED)
            if (nDaysInf < RECOVERP)
                nDaysInf++;
            else state = RECOVERED;
    }

    State getState() {
        return state;
    }

    boolean isRecovered() {
        return (state == RECOVERED);
    }

    boolean isInfected() {
        return (state == INFECTED);
    }

    boolean isImmune() {
        return (state == RECOVERED);
    }
}
